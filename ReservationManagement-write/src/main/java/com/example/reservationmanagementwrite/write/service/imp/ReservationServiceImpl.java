package com.example.reservationmanagementwrite.write.service.imp;

import com.example.reservationmanagementwrite.persistence.model.ReservationEntity;
import com.example.reservationmanagementwrite.persistence.model.ReservationStatus;
import com.example.reservationmanagementwrite.write.exception.ReservationNotFoundException;
import com.example.reservationmanagementwrite.write.exception.SeatAlreadyReservedException;
import com.example.reservationmanagementwrite.write.model.Reservation;
import com.example.reservationmanagementwrite.write.model.command.CreateReservationCommand;
import com.example.reservationmanagementwrite.write.repository.ReservationWriteRepository;
import com.example.reservationmanagementwrite.write.repository.data.EventData;
import com.example.reservationmanagementwrite.write.service.ReservationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.core.convert.converter.Converter;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Write-side application service impl.
 * Orchestrates domain logic + persistence + event publishing to broker.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {
    private final ReservationWriteRepository reservationWriteRepository;
    private final Converter<Reservation, ReservationEntity> reservationToEntityConverter;
    private final Converter<ReservationEntity, Reservation> entityToReservationConverter;
    private final Converter<CreateReservationCommand, Reservation> createCommandToReservationConverter;
    private final Converter<ReservationEntity, EventData> reservationEntityEventDataConverter;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public void createReservation(CreateReservationCommand reservationCommand) {
//        reservationWriteRepository.createReservation(reservationCommand);
        if (reservationWriteRepository.existsBySeatNumberAndStatusIn(
                reservationCommand.seatNumber(),
                List.of(ReservationStatus.CREATED, ReservationStatus.PAID))) {
            throw new SeatAlreadyReservedException(reservationCommand.seatNumber());
        }

        var reservation = createCommandToReservationConverter.convert(reservationCommand);
        var saved = reservationWriteRepository.save(reservationToEntityConverter.convert(reservation));


        publishEvent(saved);
    }

    @Override
    public void payForReservation(Long reservationId) {
//        reservationWriteRepository.pay(reservationId);
        var reservationFromDb = reservationWriteRepository
                .findById(reservationId)
                .orElseThrow(() -> new ReservationNotFoundException(reservationId));
        if (reservationFromDb.getStatus() != ReservationStatus.CREATED) {
            throw new IllegalArgumentException();
        }

        var reservation = entityToReservationConverter.convert(reservationFromDb)
                .markAs(ReservationStatus.PAID);
        var saved = reservationWriteRepository.save(reservationToEntityConverter.convert(reservation));

        publishEvent(saved);
    }

    @Override
    public void cancelReservation(Long reservationId) {
//        reservationWriteRepository.cancel(reservationId);
        var reservationFromDb = reservationWriteRepository
                .findById(reservationId)
                .orElseThrow(() -> new ReservationNotFoundException(reservationId));
        if (reservationFromDb.getStatus() == ReservationStatus.CANCELLED)
            throw new IllegalArgumentException("Already cancelled");

        var reservation = entityToReservationConverter.convert(reservationFromDb)
                .markAs(ReservationStatus.CANCELLED);
        var saved = reservationWriteRepository.save(reservationToEntityConverter.convert(reservation));

        publishEvent(saved);
    }

    @SneakyThrows
    private void publishEvent(ReservationEntity reservation) {
        var json = new ObjectMapper().writeValueAsString(
                reservationEntityEventDataConverter.convert(reservation)
        );
        var routingKey = "reservation." + reservation.getStatus().toString().toLowerCase();
        rabbitTemplate.convertAndSend("x.reservation", routingKey, json);
    }
}

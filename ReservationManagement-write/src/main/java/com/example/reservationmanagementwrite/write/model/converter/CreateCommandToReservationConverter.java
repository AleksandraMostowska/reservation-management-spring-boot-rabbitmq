package com.example.reservationmanagementwrite.write.model.converter;

import com.example.reservationmanagementwrite.persistence.model.ReservationStatus;
import com.example.reservationmanagementwrite.write.model.Reservation;
import com.example.reservationmanagementwrite.write.model.command.CreateReservationCommand;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Transforms inbound CreateReservationCommand → new Reservation aggregate state
 * before persisting + emitting creation event.
 */
@Component
public class CreateCommandToReservationConverter implements Converter<CreateReservationCommand, Reservation> {

    @Override
    public Reservation convert(CreateReservationCommand source) {
        return Reservation.builder()
                .seatNumber(source.seatNumber())
                .clientEmail(source.clientEmail())
                .status(ReservationStatus.CREATED)
                .build();
    }
}


package com.example.reservationmanagementread.read.service.impl;

import com.example.reservationmanagementread.persistence.dao.ReservationEntityRepository;
import com.example.reservationmanagementread.read.model.converter.EventDataToReservationEntityConverter;
import com.example.reservationmanagementread.read.model.event.ReservationStatusChangedEvent;
import com.example.reservationmanagementread.read.service.RabbitService;
import com.example.reservationmanagementread.read.service.data.EventData;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

/**
 * RabbitMQ listener implementation for the read-side.
 * Consumes reservation-domain events, applies state to read DB,
 * and publishes local Spring events for side effects (e.g. mail).
 */
@Service
@RequiredArgsConstructor
@Transactional
public class RabbitServiceImpl implements RabbitService {
    private final ReservationEntityRepository reservationEntityRepository;
    private final ObjectMapper objectMapper;
    private final EventDataToReservationEntityConverter eventDataToEntityConverter;
    private final ApplicationEventPublisher eventPublisher;

    @RabbitListener(queues = "q.reservation.created")
    @Override
    public void handleReservationCreated(String event) {
        handleEvent(event);
    }

    @RabbitListener(queues = "q.reservation.paid")
    @Override
    public void handleReservationPaid(String event) {
        handleEvent(event);
    }

    @RabbitListener(queues = "q.reservation.cancelled")
    @Override
    public void handleReservationCancelled(String event) {
        handleEvent(event);
    }

    @SneakyThrows
    private void handleEvent(String event) {
        var eventData = objectMapper.readValue(event, EventData.class);
        var entity = eventDataToEntityConverter.convert(eventData);
        reservationEntityRepository.save(entity);

        eventPublisher.publishEvent(new ReservationStatusChangedEvent(entity.getClientEmail(), entity.getStatus()));

    }
}

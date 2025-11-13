package com.example.reservationmanagementread.read.service.data;

import com.example.reservationmanagementread.persistence.model.ReservationEntity;
import com.example.reservationmanagementread.persistence.model.ReservationStatus;
import com.example.reservationmanagementread.read.model.deserializer.LocalDateTimeDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.time.LocalDateTime;

/**
 * Read-side representation of incoming reservation event payload.
 * Used to hydrate / update read model persistence from event stream.
 */
public record EventData(
        Long id,
        Long seatNumber,
        String clientEmail,
        ReservationStatus status,
        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
        LocalDateTime createdAt,
        @JsonDeserialize(using = LocalDateTimeDeserializer.class)
        LocalDateTime updatedAt
) {
}

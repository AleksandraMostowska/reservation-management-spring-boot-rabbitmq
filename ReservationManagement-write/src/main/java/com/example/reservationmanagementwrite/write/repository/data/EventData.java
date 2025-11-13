package com.example.reservationmanagementwrite.write.repository.data;

import com.example.reservationmanagementwrite.persistence.model.ReservationStatus;
import com.example.reservationmanagementwrite.write.model.serializer.LocalDateTimeSerializer;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import java.time.LocalDateTime;

/**
 * Write-side event payload DTO.
 * This record is what gets serialized and published into the broker
 */
public record EventData(
        Long id,
        Long seatNumber,
        String clientEmail,
        ReservationStatus status,
        @JsonSerialize(using = LocalDateTimeSerializer.class)
        LocalDateTime createdAt,
        @JsonSerialize(using = LocalDateTimeSerializer.class)
        LocalDateTime updatedAt
) {
}

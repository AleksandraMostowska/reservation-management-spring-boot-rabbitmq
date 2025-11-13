package com.example.reservationmanagementwrite.write.model;

import com.example.reservationmanagementwrite.persistence.model.ReservationStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Write-side domain model for reservations.
 * Captures state changes and domain operations before persistence + event emission.
 */
@Getter
@Builder
public class Reservation {

    private Long id;
    private Long seatNumber;
    private String clientEmail;
    private ReservationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Reservation markAs(ReservationStatus status) {
        return Reservation
                .builder()
                .id(id)
                .seatNumber(seatNumber)
                .clientEmail(clientEmail)
                .status(status)
                .createdAt(createdAt)
                .updatedAt(LocalDateTime.now())
                .build();
    }
}

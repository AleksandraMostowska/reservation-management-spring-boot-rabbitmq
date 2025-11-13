package com.example.reservationmanagementread.read.model.view;

import com.example.reservationmanagementread.persistence.model.ReservationStatus;

import java.time.LocalDateTime;

/**
 * Projection interface returned from the read DB.
 * Only exposes fields needed for read use-cases.
 */
public interface ReservationView {
    Long getId();
    Long getSeatNumber();
    ReservationStatus getStatus();
    LocalDateTime getCreatedAt();
}

package com.example.reservationmanagementread.read.model.event;

import com.example.reservationmanagementread.persistence.model.ReservationStatus;

/**
 * Simple read event representation used on read side.
 * This is emitted when reservation status has changed.
 * Contains only the minimal data needed by listeners / projections.
 */
public record ReservationStatusChangedEvent(String email, ReservationStatus status) {
}

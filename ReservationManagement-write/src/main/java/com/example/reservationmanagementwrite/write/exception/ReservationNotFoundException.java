package com.example.reservationmanagementwrite.write.exception;

/**
 * Domain exception.
 * Thrown when a write-side operation expects a reservation to exist but it doesn't.
 */
public class ReservationNotFoundException extends RuntimeException {
    public ReservationNotFoundException(Long id) {
        super("Reservation not found with id: " + id);
    }
}


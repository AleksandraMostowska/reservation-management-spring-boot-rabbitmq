package com.example.reservationmanagementread.read.exception;

/**
 * Exception thrown when a reservation is not found on the read side.
 * Used by query operations to signal 404 scenarios.
 */
public class ReservationNotFoundException extends RuntimeException {
    public ReservationNotFoundException(Long id) {
        super("Reservation not found with id: " + id);
    }
}


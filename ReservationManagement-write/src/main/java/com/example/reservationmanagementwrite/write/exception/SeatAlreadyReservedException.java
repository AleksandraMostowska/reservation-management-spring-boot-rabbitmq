package com.example.reservationmanagementwrite.write.exception;

/**
 * Domain exception.
 * Thrown when a seat is already taken and a CREATE command tries to reserve it again.
 */
public class SeatAlreadyReservedException extends RuntimeException {
    public SeatAlreadyReservedException(Long seatNumber) {
        super("Seat " + seatNumber + " is already reserved.");
    }
}

package com.example.reservationmanagementwrite.write.model.command;

/**
 * Represents intention to create a new reservation.
 * Command is validated + handled by use case/service → persistence + event emission.
 */
public record CreateReservationCommand (
        Long seatNumber,
        String clientEmail
) {
}

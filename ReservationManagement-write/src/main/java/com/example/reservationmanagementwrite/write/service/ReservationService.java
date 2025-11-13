package com.example.reservationmanagementwrite.write.service;

import com.example.reservationmanagementwrite.write.model.command.CreateReservationCommand;

/**
 * Write-side application service.
 * Executes commands (create/pay/cancel) and orchestrates domain operations + persistence + event publishing.
 */
public interface ReservationService {
    void createReservation(CreateReservationCommand reservationCommand);
    void payForReservation(Long reservationId);
    void cancelReservation(Long reservationId);
}

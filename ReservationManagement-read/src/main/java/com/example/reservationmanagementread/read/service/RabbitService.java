package com.example.reservationmanagementread.read.service;

/**
 * Abstraction for handling reservation-domain events coming from RabbitMQ.
 * Each method represents a specific event type this read-side reacts to.
 */
public interface RabbitService {
    void handleReservationCreated(String event);
    void handleReservationPaid(String event);
    void handleReservationCancelled(String event);

}

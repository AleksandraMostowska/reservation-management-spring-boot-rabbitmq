package com.example.reservationmanagementread.read.service;

/**
 * Abstraction for sending emails from the read side.
 * Allows swapping the actual email provider/implementation.
 */
public interface EmailService {
    void send(String email, String subject, String content);
}

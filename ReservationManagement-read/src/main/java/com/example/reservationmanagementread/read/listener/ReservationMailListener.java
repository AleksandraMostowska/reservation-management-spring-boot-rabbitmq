package com.example.reservationmanagementread.read.listener;

import com.example.reservationmanagementread.read.model.event.ReservationStatusChangedEvent;
import com.example.reservationmanagementread.read.service.EmailService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Async listener responsible for sending an email notification when the reservation status changes.
 * Triggered AFTER the transaction is committed to ensure we do not send mails on rolled back operations.
 */
@Component
@RequiredArgsConstructor
public class ReservationMailListener {
    private final EmailService emailService;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handleReservationMail(ReservationStatusChangedEvent event) {
        var status = event.status().toString().toLowerCase();
        emailService.send(event.email(), "Reservation " + status, "Your reservation has been " + status + ".");
    }
}

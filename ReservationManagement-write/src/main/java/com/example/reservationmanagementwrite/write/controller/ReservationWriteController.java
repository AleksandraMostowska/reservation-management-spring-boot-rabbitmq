package com.example.reservationmanagementwrite.write.controller;

import com.example.reservationmanagementwrite.write.model.command.CreateReservationCommand;
import com.example.reservationmanagementwrite.write.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * WRITE-side API.
 * Accepts commands (create/pay/cancel) and delegates them to domain application service.
 * No read data returned here – only command execution acknowledgement.
 */
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationWriteController {
    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<?> createReservation(@RequestBody CreateReservationCommand command) {
        reservationService.createReservation(command);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<Void> payReservation(@PathVariable("id") Long reservationId) {
        reservationService.payForReservation(reservationId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelReservation(@PathVariable("id") Long reservationId) {
        reservationService.cancelReservation(reservationId);
        return ResponseEntity.ok().build();
    }
}

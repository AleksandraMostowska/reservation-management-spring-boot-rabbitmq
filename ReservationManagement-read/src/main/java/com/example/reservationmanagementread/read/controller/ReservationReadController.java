package com.example.reservationmanagementread.read.controller;

import com.example.reservationmanagementread.read.model.Reservation;
import com.example.reservationmanagementread.read.model.view.ReservationView;
import com.example.reservationmanagementread.read.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller exposing read-side reservation endpoints.
 * Only responsible for returning data — no business logic inside.
 */
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationReadController {

    private final ReservationService reservationService;

    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        List<Reservation> reservations = reservationService.findAll();
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable("id") Long id) {
        Reservation reservation = reservationService.findById(id);
        return ResponseEntity.ok(reservation);
    }


    @GetMapping("/email")
    public ResponseEntity<List<ReservationView>> getReservationsByEmail(@RequestParam("email") String email) {
        List<ReservationView> reservations = reservationService.findByClientEmail(email);
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/email/page")
    public ResponseEntity<Page<ReservationView>> getReservationsPageByEmail(
            @RequestParam String email,
            @RequestParam int page,
            @RequestParam int size) {
        Page<ReservationView> reservations =
                reservationService.findByClientEmailWithPagination(email, PageRequest.of(page, size));
        return ResponseEntity.ok(reservations);
    }
}


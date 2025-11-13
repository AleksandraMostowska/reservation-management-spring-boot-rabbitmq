package com.example.reservationmanagementread.read.service;

import com.example.reservationmanagementread.read.model.Reservation;
import com.example.reservationmanagementread.read.model.view.ReservationView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Read-side service exposing reservation query operations.
 * Acts as the main API used by controllers to access read data.
 */
public interface ReservationService {
    Reservation findById(Long reservationId);
    List<Reservation> findAll();
    Page<ReservationView> findByClientEmailWithPagination(String email, Pageable pageable);
    List<ReservationView> findByClientEmail(String clientEmail);
}

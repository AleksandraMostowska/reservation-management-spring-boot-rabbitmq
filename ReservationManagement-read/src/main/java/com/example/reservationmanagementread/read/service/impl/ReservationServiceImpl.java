package com.example.reservationmanagementread.read.service.impl;

import com.example.reservationmanagementread.read.exception.ReservationNotFoundException;
import com.example.reservationmanagementread.read.model.Reservation;
import com.example.reservationmanagementread.read.model.converter.EntityToReservationConverter;
import com.example.reservationmanagementread.read.model.view.ReservationView;
import com.example.reservationmanagementread.read.repository.ReservationReadRepository;
import com.example.reservationmanagementread.read.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ReservationService implementation.
 * Delegates to read-side JPA repository and maps entities into read models.
 */
@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {
    private final ReservationReadRepository reservationReadRepository;
    private final EntityToReservationConverter entityToReservationConverter;

    @Override
    public Reservation findById(Long reservationId) {
        return reservationReadRepository
                .findById(reservationId)
                .map(entityToReservationConverter::convert)
                .orElseThrow(() -> new ReservationNotFoundException(reservationId));
    }

    @Override
    public List<Reservation> findAll() {
        return reservationReadRepository
                .findAll()
                .stream()
                .map(entityToReservationConverter::convert)
                .toList();
    }

    @Override
    public Page<ReservationView> findByClientEmailWithPagination(String email, Pageable pageable) {
        return reservationReadRepository
                .findByClientEmail(email, pageable);
    }


    @Override
    public List<ReservationView> findByClientEmail(String clientEmail) {
        return reservationReadRepository.findByClientEmail(clientEmail);
    }


}

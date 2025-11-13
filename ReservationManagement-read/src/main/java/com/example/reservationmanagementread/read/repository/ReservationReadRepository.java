package com.example.reservationmanagementread.read.repository;

import com.example.reservationmanagementread.persistence.model.ReservationEntity;
import com.example.reservationmanagementread.read.model.view.ReservationView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Read-side JPA repository.
 * Uses Spring Data projections to return only fields needed by queries.
 */
public interface ReservationReadRepository extends JpaRepository<ReservationEntity, Long> {
    Page<ReservationView> findByClientEmail(String email, Pageable pageable);
    List<ReservationView> findByClientEmail(String clientEmail);

}

package com.example.reservationmanagementread.persistence.dao;

import com.example.reservationmanagementread.persistence.model.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Write endpoint for read-side persistence (read DB).
 * Stores ReservationEntity records that get updated from domain events.
 */
public interface ReservationEntityRepository extends JpaRepository<ReservationEntity, Long> {
    List<ReservationEntity> findByClientEmail(String clientEmail);
}

package com.example.reservationmanagementwrite.write.repository;

import com.example.reservationmanagementwrite.persistence.model.ReservationEntity;
import com.example.reservationmanagementwrite.persistence.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * WRITE-side repository.
 * Persistence gateway for ReservationEntity.
 * Only write-optimized queries live here.
 */
public interface ReservationWriteRepository extends JpaRepository<ReservationEntity, Long> {
    boolean existsBySeatNumberAndStatusIn(Long seatNumber, List<ReservationStatus> statuses);
}

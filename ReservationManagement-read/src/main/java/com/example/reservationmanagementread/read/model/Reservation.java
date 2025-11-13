package com.example.reservationmanagementread.read.model;

import com.example.reservationmanagementread.persistence.model.ReservationEntity;
import com.example.reservationmanagementread.persistence.model.ReservationStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Read model representation of a reservation returned by the read layer.
 * This class is used as a projection / view model.
 */
@Getter
@Builder
public class Reservation {

    private Long id;
    private Long seatNumber;
    private String clientEmail;
    private ReservationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}

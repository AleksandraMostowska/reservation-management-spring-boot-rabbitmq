package com.example.reservationmanagementwrite.write.model.converter;

import com.example.reservationmanagementwrite.persistence.model.ReservationEntity;
import com.example.reservationmanagementwrite.write.model.Reservation;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Maps Reservation JPA entity → Reservation aggregate model.
 * Used when rebuilding domain state from persistence.
 */
@Component
public class EntityToReservationConverter implements Converter<ReservationEntity, Reservation> {

    @Override
    public Reservation convert(ReservationEntity entity) {
        return Reservation.builder()
                .id(entity.getId())
                .seatNumber(entity.getSeatNumber())
                .clientEmail(entity.getClientEmail())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}


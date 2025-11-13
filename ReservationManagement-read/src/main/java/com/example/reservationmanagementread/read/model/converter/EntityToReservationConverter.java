package com.example.reservationmanagementread.read.model.converter;

import com.example.reservationmanagementread.persistence.model.ReservationEntity;
import com.example.reservationmanagementread.read.model.Reservation;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Spring Converter used to map a persistence ReservationEntity
 * to the read side Reservation model.
 * This keeps mapping logic isolated and re-usable for any Spring layer.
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


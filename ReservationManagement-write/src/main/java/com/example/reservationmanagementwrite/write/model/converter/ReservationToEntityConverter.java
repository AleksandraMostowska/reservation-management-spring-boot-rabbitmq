package com.example.reservationmanagementwrite.write.model.converter;

import com.example.reservationmanagementwrite.persistence.model.ReservationEntity;
import com.example.reservationmanagementwrite.write.model.Reservation;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Maps Reservation aggregate → ReservationEntity for persistence.
 * Used when persisting state changes to the write DB.
 */
@Component
public class ReservationToEntityConverter implements Converter<Reservation, ReservationEntity> {

    @Override
    public ReservationEntity convert(Reservation source) {
        return ReservationEntity.builder()
                .id(source.getId())
                .seatNumber(source.getSeatNumber())
                .clientEmail(source.getClientEmail())
                .status(source.getStatus())
                .createdAt(source.getCreatedAt())
                .updatedAt(source.getUpdatedAt())
                .build();
    }
}

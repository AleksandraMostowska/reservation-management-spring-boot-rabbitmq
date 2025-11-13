package com.example.reservationmanagementwrite.write.model.converter;

import com.example.reservationmanagementwrite.persistence.model.ReservationEntity;
import com.example.reservationmanagementwrite.write.model.Reservation;
import com.example.reservationmanagementwrite.write.repository.data.EventData;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Maps ReservationEntity → EventData before publishing to message broker.
 * This ensures events always carry a consistent DTO payload (no JPA leaking).
 */
@Component
public class ReservationEntityToEventDataConverter implements Converter<ReservationEntity, EventData> {


    @Override
    public EventData convert(ReservationEntity source) {
        return new EventData(
                source.getId(),
                source.getSeatNumber(),
                source.getClientEmail(),
                source.getStatus(),
                source.getCreatedAt(),
                source.getUpdatedAt()
        );
    }
}

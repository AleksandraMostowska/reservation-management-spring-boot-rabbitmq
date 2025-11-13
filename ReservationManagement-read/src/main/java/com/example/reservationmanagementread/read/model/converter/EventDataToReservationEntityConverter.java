package com.example.reservationmanagementread.read.model.converter;

import com.example.reservationmanagementread.persistence.model.ReservationEntity;
import com.example.reservationmanagementread.read.service.data.EventData;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/**
 * Spring Converter that maps incoming EventData (from event-stream / broker / API)
 * into the persistence ReservationEntity used on the read DB side.
 * Keeps transformation clean and centralized.
 */
@Component
public class EventDataToReservationEntityConverter implements Converter<EventData, ReservationEntity> {

    @Override
    public ReservationEntity convert(EventData source) {
        return new ReservationEntity(
                source.id(),
                source.seatNumber(),
                source.clientEmail(),
                source.status(),
                source.createdAt(),
                source.updatedAt()
        );
    }
}


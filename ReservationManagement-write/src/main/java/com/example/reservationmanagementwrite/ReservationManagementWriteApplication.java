package com.example.reservationmanagementwrite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Spring Boot entry point for the write-side service.
 */
@SpringBootApplication
@EnableJpaAuditing
public class ReservationManagementWriteApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReservationManagementWriteApplication.class, args);
    }

}

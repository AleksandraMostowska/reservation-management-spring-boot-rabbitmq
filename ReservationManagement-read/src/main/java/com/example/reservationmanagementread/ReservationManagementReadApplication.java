package com.example.reservationmanagementread;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Spring Boot entry point for the read-side service.
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class ReservationManagementReadApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReservationManagementReadApplication.class, args);
    }

}

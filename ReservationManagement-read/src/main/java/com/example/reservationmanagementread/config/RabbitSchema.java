package com.example.reservationmanagementread.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ configuration for the read-side module.
 * Declares queues and bindings for reservation domain events.
 */
@Configuration
public class RabbitSchema {

    @Bean
    public TopicExchange reservationExchange() {
        return ExchangeBuilder.topicExchange("x.reservation")
                .durable(true)
                .build();
    }

    @Bean
    public Queue createdQueue() {
        return QueueBuilder.durable("q.reservation.created")
                .build();
    }

    @Bean
    public Queue paidQueue() {
        return QueueBuilder.durable("q.reservation.paid")
                .build();
    }

    @Bean
    public Queue cancelledQueue() {
        return QueueBuilder.durable("q.reservation.cancelled")
                .build();
    }

    @Bean
    public Binding bindingCreated(Queue createdQueue, TopicExchange reservationExchange) {
        return BindingBuilder.bind(createdQueue)
                .to(reservationExchange)
                .with("reservation.created");
    }

    @Bean
    public Binding bindingPaid(Queue paidQueue, TopicExchange reservationExchange) {
        return BindingBuilder.bind(paidQueue)
                .to(reservationExchange)
                .with("reservation.paid");
    }

    @Bean
    public Binding bindingCancelled(Queue cancelledQueue, TopicExchange reservationExchange) {
        return BindingBuilder.bind(cancelledQueue)
                .to(reservationExchange)
                .with("reservation.cancelled");
    }
}

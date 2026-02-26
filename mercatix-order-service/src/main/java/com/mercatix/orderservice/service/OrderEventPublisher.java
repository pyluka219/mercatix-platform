package com.mercatix.orderservice.service;

import com.mercatix.orderservice.model.Order;
import com.mercatix.orderservice.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    @Value("${mercatix.kafka.orders-topic}")
    private String ordersTopic;

    public void publishOrderCreated(Order order) {
        OrderCreatedEvent event = new OrderCreatedEvent(
                order.getId(),
                order.getUserId(),
                order.getAmount(),
                order.getCreatedAt()
        );

        kafkaTemplate.send(ordersTopic, event);
    }
}
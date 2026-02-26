package com.mercatix.notificationservice.kafka;

import com.mercatix.notificationservice.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderCreatedListener {

    @KafkaListener(
            topics = "${mercatix.kafka.orders-topic}",
            groupId = "notification-service"
    )
    public void onOrderCreated(OrderCreatedEvent event) {
        log.info("📩 [Notification] Nuevo pedido creado. orderId={}, userId={}, amount={}",
                event.orderId(), event.userId(), event.amount());

        // hacer:
        // - enviar email
        // - guardar en una tabla
        // - llamar a otro servicio, etc.
    }
}
package com.drs.ecommerce_order_processing.consumer.Notification;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @KafkaListener(
            topics = "order-created",
            groupId = "notification-group"
    )
    public void consumeOrderCreatedEventForNotification(
            String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition
    ) {

        System.out.println("Notification Consumer Received");
        System.out.println("Partition : " + partition);
        System.out.println("Message : " + message);
    }
}
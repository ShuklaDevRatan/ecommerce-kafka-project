package com.drs.ecommerce_order_processing.consumer.Email;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    @KafkaListener(
            topics = "order-created",
            groupId = "email-group"
    )
    public void consumeOrderCreatedEventForEmail(
            String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition
    ) {

        System.out.println("Email Consumer Received");
        System.out.println("Partition : " + partition);
        System.out.println("Message : " + message);
    }
}
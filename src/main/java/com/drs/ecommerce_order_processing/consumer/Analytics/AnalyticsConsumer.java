package com.drs.ecommerce_order_processing.consumer.Analytics;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class AnalyticsConsumer {

    @KafkaListener(
            topics = "order-created",
            groupId = "analytics-group"
    )
    public void consumeOrderCreatedEventForAnalytics(
            String message,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition
    ) {

        System.out.println("Analytics Consumer Received");
        System.out.println("Partition : " + partition);
        System.out.println("Message : " + message);
    }
}
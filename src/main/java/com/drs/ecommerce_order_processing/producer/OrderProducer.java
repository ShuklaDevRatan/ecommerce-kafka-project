package com.drs.ecommerce_order_processing.producer;

import com.drs.ecommerce_order_processing.event.OrderCreatedEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate,
                         ObjectMapper objectMapper) {

        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void publishOrderCreatedEvent(OrderCreatedEvent event)
            throws JsonProcessingException {

        String jsonMessage = objectMapper.writeValueAsString(event);
        String key = String.valueOf(event.getCustomerId());
        System.out.println(
                "Publishing with key : " + key
        );
        kafkaTemplate.send(
                "order-created",
                key,
                jsonMessage
        );


        System.out.println("OrderCreatedEvent Published Successfully");
        System.out.println("Order Id : " + event.getOrderId());
    }
}
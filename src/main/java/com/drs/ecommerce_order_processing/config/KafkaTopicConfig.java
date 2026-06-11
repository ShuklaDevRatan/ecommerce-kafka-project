package com.drs.ecommerce_order_processing.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic orderCreatedTopic() {
        return TopicBuilder.name("order-created")
                .partitions(3)
                .replicas(1)
                .build();
    }

    public NewTopic orderCreatedDltTopic(){
        return TopicBuilder.name("order-created-dlt")
                .partitions(3)
                .replicas(1)
                .build();
    }
}

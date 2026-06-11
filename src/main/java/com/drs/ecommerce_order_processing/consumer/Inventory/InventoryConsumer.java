    package com.drs.ecommerce_order_processing.consumer.Inventory;

    import com.drs.ecommerce_order_processing.entity.ProcessedEvent;
    import com.drs.ecommerce_order_processing.event.OrderCreatedEvent;
    import com.drs.ecommerce_order_processing.repository.ProcessedEventRepository;
    import com.fasterxml.jackson.databind.ObjectMapper;
    import org.springframework.kafka.annotation.KafkaListener;
    import org.springframework.kafka.support.Acknowledgment;
    import org.springframework.kafka.support.KafkaHeaders;
    import org.springframework.messaging.handler.annotation.Header;
    import org.springframework.stereotype.Component;

    import java.time.LocalDateTime;

    @Component
    public class InventoryConsumer {
        private final ProcessedEventRepository processedEventRepository;
        private final ObjectMapper objectMapper;

        public InventoryConsumer(
                ProcessedEventRepository processedEventRepository,
                ObjectMapper objectMapper
        ) {
            this.processedEventRepository = processedEventRepository;
            this.objectMapper = objectMapper;
        }

        @KafkaListener(
                topics = "order-created",
                groupId = "inventory-group",
                concurrency = "2"
        )
        public void consumeOrderCreatedEvent(
                String message,
                @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                @Header(KafkaHeaders.OFFSET) long offset,
                Acknowledgment acknowledgment
        ) throws Exception {

            OrderCreatedEvent event =
                    objectMapper.readValue(
                            message,
                            OrderCreatedEvent.class
                    );

            boolean alreadyProcessed =
                    processedEventRepository.existsByEventId(
                            String.valueOf(event.getOrderId())
                    );

            System.out.println(
                    "Thread : " +
                            Thread.currentThread().getName()
            );
            System.out.println("Partition : " + partition);
            System.out.println("Offset : " + offset);
            System.out.println("Order Id : " + event.getOrderId());
            System.out.println("Already Processed : " + alreadyProcessed);
            if(alreadyProcessed)
            {
                System.out.println("Duplicate Event Ignored");

                acknowledgment.acknowledge();

                return;
            }
            System.out.println(
                    "Inventory Updated Successfully"
            );
            ProcessedEvent processedEvent = new ProcessedEvent();

            processedEvent.setEventId(
                    String.valueOf(event.getOrderId())
            );

            processedEvent.setProcessedAt(
                    LocalDateTime.now()
            );

            processedEventRepository.save(processedEvent);

            acknowledgment.acknowledge();
        }
    }
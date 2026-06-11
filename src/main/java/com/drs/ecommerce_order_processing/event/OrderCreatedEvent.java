package com.drs.ecommerce_order_processing.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreatedEvent {

    private Long orderId;

    private Long customerId;

    private Long productId;

    private Integer quantity;

    private BigDecimal amount;

    private LocalDateTime createdAt;
}

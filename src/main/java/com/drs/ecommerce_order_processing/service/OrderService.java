package com.drs.ecommerce_order_processing.service;

import com.drs.ecommerce_order_processing.dto.CreateOrderRequest;
import com.drs.ecommerce_order_processing.entity.Order;
import com.drs.ecommerce_order_processing.entity.OrderStatus;
import com.drs.ecommerce_order_processing.event.OrderCreatedEvent;
import com.drs.ecommerce_order_processing.producer.OrderProducer;
import com.drs.ecommerce_order_processing.repository.OrderRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public OrderService(OrderRepository orderRepository, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.orderProducer = orderProducer;
    }

    public Order createOrder(CreateOrderRequest orderRequest) throws JsonProcessingException {
        Order order = new Order();
        order.setCustomerId(orderRequest.getCustomerId());
        order.setProductId(orderRequest.getProductId());
        order.setQuantity(orderRequest.getQuantity());
        order.setAmount(orderRequest.getAmount());
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.CREATED);
        Order saved = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent();
        event.setOrderId(saved.getId());
        event.setCustomerId(saved.getCustomerId());
        event.setProductId(saved.getProductId());
        event.setQuantity(saved.getQuantity());
        event.setAmount(saved.getAmount());
        event.setCreatedAt(saved.getCreatedAt());
        orderProducer.publishOrderCreatedEvent(event);

        return saved;
    }
}

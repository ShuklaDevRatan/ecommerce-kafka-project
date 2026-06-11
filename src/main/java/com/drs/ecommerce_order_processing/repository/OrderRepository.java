package com.drs.ecommerce_order_processing.repository;

import com.drs.ecommerce_order_processing.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order , Long> {
}

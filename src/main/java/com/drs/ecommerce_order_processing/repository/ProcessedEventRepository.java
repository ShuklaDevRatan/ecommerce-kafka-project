package com.drs.ecommerce_order_processing.repository;

import com.drs.ecommerce_order_processing.entity.ProcessedEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEvent , Long> {
    boolean existsByEventId(String eventId);
}

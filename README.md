# E-Commerce Order Processing System

## Overview

An event-driven E-Commerce Order Processing System built using Spring Boot, Apache Kafka, MySQL, and Docker.

The application demonstrates how modern distributed systems process orders asynchronously using Kafka events while ensuring reliability through retries, idempotent consumers, manual offset management, dead letter queues (DLQ), and consumer rebalancing.

---

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* Apache Kafka
* MySQL
* Docker
* Maven

---

## Features

### Order Management

* Create Orders using REST APIs
* Persist Orders in MySQL
* Publish OrderCreated events to Kafka

### Kafka Producer

* Event publishing using Kafka Producer
* JSON event serialization
* CustomerId based partitioning strategy

### Kafka Consumers

* Inventory Consumer
* Notification Consumer
* Email Consumer
* Analytics Consumer

### Reliability Features

* Manual Offset Commit
* Retry Handling
* At-Least-Once Delivery
* Idempotent Consumer Pattern
* Processed Event Tracking
* Dead Letter Queue (DLQ)

### Scalability Features

* Kafka Partitions
* Consumer Groups
* Consumer Concurrency
* Consumer Rebalancing

---

## Architecture

```text
Client
  |
  v
Order API
  |
  v
MySQL
  |
  v
Kafka Producer
  |
  v
order-created Topic
  |
  +--------------------+
  |                    |
  v                    v
Inventory         Notification

  |
  +--------------------+
  |                    |
  v                    v
Email             Analytics
```

---

## Kafka Concepts Implemented

* Producers
* Consumers
* Topics
* Partitions
* Consumer Groups
* Message Keys
* Offset Management
* Manual Acknowledgement
* Retry Mechanism
* At-Least-Once Delivery
* Idempotency
* Dead Letter Topics (DLQ)
* Consumer Rebalancing
* Partition-Level Ordering

---

## Learning Outcomes

This project demonstrates practical implementation of real-world Kafka patterns used in scalable distributed systems:

* Reliable Event Processing
* Fault Tolerance
* Duplicate Prevention
* Message Recovery
* Distributed Consumer Scaling
* Event-Driven Architecture

---

## Future Enhancements

* Microservices Separation
* Event Versioning
* Outbox Pattern
* Distributed Tracing
* Kubernetes Deployment

---

## Author

Dev Ratan Shukla

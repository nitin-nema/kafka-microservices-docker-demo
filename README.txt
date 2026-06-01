
KAFKA + MICROSERVICES + DOCKER DEMO

Kafka Concepts:
1. Broker
2. Topic
3. Partition
4. Producer
5. Consumer

Event Driven Flow:

Order Service
   ↓
Kafka Topic
   ↓
Notification Service

RUN STEPS

1. Install Docker Desktop

2. Run Kafka

docker compose up -d

3. Verify

docker ps

4. Create Topic

docker exec -it kafka bash

kafka-topics --create --topic orders-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

5. Run Producer Application

OrderProducerApplication.java

6. Run Consumer Application

NotificationConsumerApplication.java

TEST API

POST http://localhost:8081/orders/101

EXPECTED

Producer:
Message Published to Kafka : Order Created : 101

Consumer Console:
Notification Service Received : Order Created : 101

Kafka UI:
http://localhost:8080


package com.example.producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    KafkaTemplate<String, String> kafkaTemplate;  // KafkaTemplate to send messages to Kafka

    private static final String TOPIC = "orders-topic";

    @PostMapping("/{orderId}")
    public String createOrder(@PathVariable String orderId) {

        String message = "Order Created : " + orderId;

        kafkaTemplate.send(TOPIC, message); //

        return "Message Published to Kafka : " + message;
    }
}

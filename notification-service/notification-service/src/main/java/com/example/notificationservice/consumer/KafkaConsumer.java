package com.example.notificationservice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "orders-topic", groupId = "group1")
    public void consume(String order) {

        System.out.println("Order Received: " + order);
    }
}
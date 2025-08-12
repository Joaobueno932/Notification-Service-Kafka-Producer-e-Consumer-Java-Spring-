package com.example.notify.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {
    @KafkaListener(topics = "notifications", groupId = "notification-service")
    public void onMessage(String payload) {
        System.out.println("Received notification: " + payload);
    }
}

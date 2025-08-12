package com.example.notify.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationProducer {
    private final KafkaTemplate<String, String> template;
    public NotificationProducer(KafkaTemplate<String, String> template) {this.template = template;}
    public void send(String topic, String payload) { template.send(topic, payload); }
}

package com.example.notify.web;

import com.example.notify.kafka.NotificationProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {
    private final NotificationProducer producer;
    public NotificationController(NotificationProducer producer) {this.producer = producer;}

    @PostMapping
    public String send(@RequestParam String message) {
        producer.send("notifications", message);
        return "ok";
    }
}

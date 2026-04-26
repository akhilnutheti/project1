package com.karolium.amqp.controller;

import com.karolium.amqp.service.impl.MessagePublisherServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/i/messages")
public class MessageController {

    private final MessagePublisherServiceImpl publisher;

    public MessageController(MessagePublisherServiceImpl publisher) {
        this.publisher = publisher;
    }

    @PostMapping("/{brokerName}")
    public ResponseEntity<String> publishMessage(
            @PathVariable String brokerName,
            @RequestParam String exchange,
            @RequestParam String routingKey,
            @RequestBody Object payload) {

        publisher.sendToBroker(brokerName, exchange, routingKey, payload);

        return ResponseEntity.ok(
                "Message sent to broker [" + brokerName + "]"
        );
    }

}
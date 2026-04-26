package com.karolium.amqp.service;

import org.springframework.amqp.core.Message;

public interface MessagePublisherService {

    void sendToBroker(String broker, String exchange, String routingKey, Object payload);

    Message recieveFromQueue(String queue);
}

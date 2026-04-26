package com.karolium.amqp.service.impl;

import com.karolium.amqp.config.RabbitMQConfig;
import com.karolium.amqp.logging.CustomLogger;
import com.karolium.amqp.service.MessagePublisherService;
import com.karolium.amqp.tenant.bootstrap.TenantConfigLoader;
import org.springframework.amqp.core.Message;
import org.springframework.stereotype.Service;

@Service
public class MessagePublisherServiceImpl implements MessagePublisherService {
    private final CustomLogger logger = new CustomLogger(MessagePublisherServiceImpl.class);

    private final RabbitMQConfig config;

    public MessagePublisherServiceImpl(RabbitMQConfig config) {
        this.config = config;
    }

    @Override
    public void sendToBroker(String broker, String exchange, String routingKey, Object payload) {

        config.rabbitTemplate(broker).convertAndSend(exchange, routingKey, payload);
        logger.info("posted message: {} to exchange : {} ",payload,exchange);
    }

    @Override
    public Message recieveFromQueue(String queue) {
        return config.rabbitTemplate(queue).receive();
    }

}

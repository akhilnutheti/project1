package com.karolium.amqp.service.impl;

import com.karolium.amqp.logging.CustomLogger;
import com.karolium.amqp.service.MessageListener;
import org.springframework.amqp.core.Message;
import com.rabbitmq.client.Channel;

import java.nio.charset.StandardCharsets;

public class TenantAwareMessageListener<T> implements MessageListener<T> {

    private final CustomLogger logger =
            new CustomLogger(TenantAwareMessageListener.class);
    @Override
    public void onMessage(T payload, Message message) {
        logger.info("Tenant Aware System queue message: " + payload);

    }

    @Override
    public void onMessage(Message message, Channel channel)
            throws Exception {

        try {
            // deserialize
            String payload = new String(
                    message.getBody(),
                    StandardCharsets.UTF_8
            );
            onMessage((T) payload, message);

        } catch (Exception ex) {
            logger.error("Listening to tenant aware queue message failed: {}" , ex.getMessage());

        }
    }

}

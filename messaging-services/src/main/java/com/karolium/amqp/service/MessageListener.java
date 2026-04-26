package com.karolium.amqp.service;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.listener.api.ChannelAwareMessageListener;

public interface MessageListener<T> extends ChannelAwareMessageListener {
    void onMessage(T payload, Message message);

    void onMessage(Message message, Channel channel)
            throws Exception;
}
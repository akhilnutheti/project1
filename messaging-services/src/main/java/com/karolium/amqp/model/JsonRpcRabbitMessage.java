package com.karolium.amqp.model;

import java.io.Serializable;

/**
 * JSON-RPC 2.0 compliant message for RabbitMQ
 *
 * - jsonrpc: required by JSON-RPC
 * - method: represents the event or command name
 * - params: business payload
 * - id: maps to RabbitMQ correlationId
 *
 * NOTE:
 * Exchange, routingKey, and headers MUST be handled
 * by RabbitMQ (AMQP properties), NOT inside this POJO.
 */
public class JsonRpcRabbitMessage<T> implements Serializable {

    /** JSON-RPC version (MUST be "2.0") */
    private final String jsonrpc = "2.0";

    /** Logical operation or event name (e.g., order.created) */
    private String method;

    /** Business payload */
    private T params;

    /** Correlation identifier (maps to AMQP correlationId) */
    private String id;

    public JsonRpcRabbitMessage() {
    }

    public JsonRpcRabbitMessage(String method, T params, String id) {
        this.method = method;
        this.params = params;
        this.id = id;
    }

    public String getJsonrpc() {
        return jsonrpc;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public T getParams() {
        return params;
    }

    public void setParams(T params) {
        this.params = params;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
package com.karolium.amqp.config.factory;

import com.karolium.amqp.tenant.context.TenantContext;
import org.springframework.amqp.rabbit.connection.AbstractRoutingConnectionFactory;

public class RabbitRoutingConnectionFactory
        extends AbstractRoutingConnectionFactory {

    public RabbitRoutingConnectionFactory() {

    }
    @Override
    protected Object determineCurrentLookupKey() {
        String tenantId = TenantContext.getTenantId();
        if (tenantId == null) {
            throw new IllegalStateException("No tenant set in TenantContext");
        }
        return tenantId;
    }

}


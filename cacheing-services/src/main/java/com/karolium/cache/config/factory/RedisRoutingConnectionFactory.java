package com.karolium.cache.config.factory;

import com.karolium.cache.tenant.context.TenantContext;
import org.springframework.data.redis.connection.RedisClusterConnection;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.connection.RedisSentinelConnection;

import java.util.Map;

public class RedisRoutingConnectionFactory implements RedisConnectionFactory {

    private final Map<Object, RedisConnectionFactory> targetFactories;

    public RedisRoutingConnectionFactory(Map<Object, RedisConnectionFactory> targetFactories) {
        this.targetFactories = targetFactories;
    }

    protected RedisConnectionFactory determineTargetFactory() {
        String tenantId = TenantContext.getTenantId();
        if (tenantId == null) {
            throw new IllegalStateException("No tenant set in TenantContext");
        }
        return targetFactories.get(tenantId);
    }

    @Override
    public RedisConnection getConnection() {
        return determineTargetFactory().getConnection();
    }

    @Override
    public RedisClusterConnection getClusterConnection() {
        return null;
    }

    @Override
    public RedisSentinelConnection getSentinelConnection() {
        return null;
    }

    // Delegate all other required methods (getSentinelConnection, getClusterConnection, etc.)
    @Override
    public boolean getConvertPipelineAndTxResults() {
        return determineTargetFactory().getConvertPipelineAndTxResults();
    }

    @Override
    public DataAccessException translateExceptionIfPossible(RuntimeException ex) {
        return determineTargetFactory().translateExceptionIfPossible(ex);
    }


    public void refresh() {
        // close old connections if needed
        // re-resolve tenant factories safely
    }


    // In Spring Data Redis 3.x, you'll need to delegate any reactive methods if using them
}
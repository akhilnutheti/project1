package com.karolium.metadata.model;

/**
 * Interface that marks a metadata object as eligible for caching.
 * Provides TTL (time-to-live) configuration for cache entries.
 */
public interface Cacheable {

    boolean isCacheable();

    void setCacheable(boolean cacheable);

    void setTtlInMillies(long ttlInMillies);

    long getTtlInMillies();
}

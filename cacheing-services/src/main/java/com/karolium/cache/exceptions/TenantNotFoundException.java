package com.karolium.cache.exceptions;

public class TenantNotFoundException extends RuntimeException {

    public TenantNotFoundException(String schemaName) {
        super("Tenant not found: " + schemaName);
    }
}
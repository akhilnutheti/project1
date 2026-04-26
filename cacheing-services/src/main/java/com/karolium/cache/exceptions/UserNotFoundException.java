package com.karolium.cache.exceptions;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String schemaName) {
        super("User not found: " + schemaName);
    }
}


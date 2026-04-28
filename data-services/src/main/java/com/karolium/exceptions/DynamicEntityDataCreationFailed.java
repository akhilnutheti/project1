package com.karolium.exceptions;

public class DynamicEntityDataCreationFailed extends RuntimeException {

    public DynamicEntityDataCreationFailed(String entityName, String message) {
        super("Failed to create data for entity: " + entityName + ", reason: " + message);
    }
}
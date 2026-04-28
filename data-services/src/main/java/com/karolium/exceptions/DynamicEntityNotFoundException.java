package com.karolium.exceptions;

public class DynamicEntityNotFoundException extends RuntimeException {

    public DynamicEntityNotFoundException(String entityName, Long id) {
        super("No record found for entity [" + entityName + "] with id: " + id);
    }
}
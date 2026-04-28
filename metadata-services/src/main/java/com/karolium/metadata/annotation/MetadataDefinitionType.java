package com.karolium.metadata.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.karolium.metadata.enums.MetadataType;

/**
 * Marks a REST controller as owning a specific metadata definition and type.
 * The aspect uses this to validate MetadataRequest.definition and MetadataRequest.type against
 * the declared domain class and MetadataType before the method executes.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface MetadataDefinitionType {
    Class<?> value();
    MetadataType type();
}

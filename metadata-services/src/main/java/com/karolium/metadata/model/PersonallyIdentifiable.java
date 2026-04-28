package com.karolium.metadata.model;

/**
 * Interface to mark metadata objects that contain or relate to
 * personally identifiable information (PII).
 */
public interface PersonallyIdentifiable {

    boolean isPersonallyIdentifiable();

    void setPersonallyIdentifiable(boolean personallyIdentifiable);
}

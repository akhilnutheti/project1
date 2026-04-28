package com.karolium.services;

import com.karolium.dto.EntitySchemaRequest;

public interface EntitySchemaService {
    void loadEntity(EntitySchemaRequest request);
    void reloadSessionFactory(String tenantId);
}

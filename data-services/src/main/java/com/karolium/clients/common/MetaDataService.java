package com.karolium.clients.common;

import java.util.List;
import java.util.Map;

import com.karolium.dto.MetadataResponse;
import com.karolium.dto.MetadataSummaryResponse;
import com.karolium.util.enums.MetadataType;

public interface MetaDataService {

    /**
     * Finds a single entity metadata record by its database ID.
     */
    Map<String, Object> getByNameAndType(String name, MetadataType type);

    List<MetadataSummaryResponse> getAllByType(MetadataType type, String tenantId);
}

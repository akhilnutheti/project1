package com.karolium.dto;

import java.io.Serializable;
import java.util.Map;

import com.karolium.util.enums.MetadataType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.With;

/**
 * Request body for creating or updating a Metadata record.
 */
@Builder
@Data
@With
@NoArgsConstructor
@AllArgsConstructor
public class MetadataRequest implements Serializable {

    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    String name;

    @NotNull(message = "Type is required")
    MetadataType type;

    @NotNull(message = "Definition is required")
    Map<String, Object> definition;

    // Freezable
    boolean frozenByUser;
    boolean frozenByRecaster;

    // Cacheable
    boolean cacheable;
    long ttlInMillies;

    // Personally Identifiable
    boolean personallyIdentifiable;

    int version;
}

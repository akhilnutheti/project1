package com.karolium.metadata.model.entity;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttributeMetadata {

    /**
     * Java field name (camelCase), e.g. "firstName"
     */
    @NotBlank(message = "Attribute name is required")
    @Size(max = 100)
    private String name;

    /**
     * DB column name (snake_case), e.g. "first_name"
     */
    @NotBlank(message = "Column name is required")
    @Size(max = 100)
    @Pattern(regexp = "^[a-z][a-z0-9_]*$", message = "Column name must be lowercase snake_case")
    private String columnName;

    /**
     * SQL data type, e.g. "VARCHAR", "BIGINT", "BOOLEAN", "TIMESTAMP", "TEXT", "NUMERIC"
     */
    @NotBlank(message = "Data type is required")
    @Size(max = 50)
    private String dataType;

    /**
     * Maximum length for VARCHAR/CHAR types; 0 or negative means no limit / not applicable
     */
    @Min(0) @Max(65535)
    private Integer maxLength;

    /**
     * Numeric precision (e.g. 18 for NUMERIC(18,4))
     */
    @Min(0) @Max(38)
    private Integer precision;

    /**
     * Numeric scale (e.g. 4 for NUMERIC(18,4))
     */
    @Min(0) @Max(38)
    private Integer scale;

    /**
     * SQL default value expression, e.g. "'N/A'", "0", "CURRENT_TIMESTAMP"
     */
    private Object defaultValue;

    /**
     * Human-readable label shown in UI
     */
    @NotBlank(message = "Display name is required")
    @Size(max = 200)
    private String displayName;

    /**
     * Whether the column allows NULL
     */
    private boolean nullable = true;

    /**
     * Whether the column must be unique on its own (single-column unique constraint)
     */
    private boolean uniqueColumn = false;
}

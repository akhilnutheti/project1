package com.karolium.metadata.tenant.secrets.config;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class TenantSecrets {
    private String dbUri;
    private String dbDDLUser;
    private String dbDDLPassword;
    private boolean dbSSLEnabled;
    private String poolName;
    private String dbName;
    private String dbSchemaName;
}

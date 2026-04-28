package com.karolium.metadata.tenant.config;


import java.io.Serial;
import java.io.Serializable;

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
public class TenantConfig implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String tenantId;
    private String env;
    private String tenantSubdomain;
    private String namespaceName;
    private String region;
    private String accessKey;
    private String secretKey;
    private String secretName;
    private Integer size;
    private Integer poolSize;
    private Integer connectionTimeout;
    private Integer idleTimeout;
    private Integer maxLife;
    private Integer minIdleTime;
    private Boolean isDedicated;
}

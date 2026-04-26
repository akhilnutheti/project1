package com.karolium.amqp.config;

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
public class BrokerConfig {
    String name;          // logical name e.g. "b1", "b2"
    String host;
    int port;
    String username;
    String password;
    String virtualHost;
    boolean ssl;
}

package com.karolium.amqp.tenant.secrets.impl;

import com.karolium.amqp.tenant.config.TenantConfig;
import com.karolium.amqp.tenant.secrets.config.TenantSecrets;
import com.karolium.amqp.constants.BaseConstants;

import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import com.karolium.amqp.tenant.secrets.VaultService;
import org.springframework.stereotype.Component;

@Component
public class TenantSecretsService {

    @Autowired
    VaultService vaultService;

    public TenantSecrets resolve(TenantConfig config) throws ParseException {
        String secretNamePrefix = config.getSecretName();

        String accessKey = config.getAccessKey();
        String secretKey = config.getSecretKey();

       return TenantSecrets.builder()
                .host(vaultService.retrieveSecret(
                        BaseConstants.RABBITMQ_HOST,
                        secretNamePrefix,
                        accessKey,
                        secretKey)
                )
                .port(Integer.parseInt(vaultService.retrieveSecret(
                        BaseConstants.RABBITMQ_PORT,
                        secretNamePrefix,
                        accessKey,
                        secretKey)))
                .username(vaultService.retrieveSecret(
                        BaseConstants.RABBITMQ_USERNAME,
                        secretNamePrefix,
                        accessKey,
                        secretKey))
                .password(vaultService.retrieveSecret(
                        BaseConstants.RABBITMQ_PASSWORD,
                        secretNamePrefix,
                        accessKey,
                        secretKey))
                .sslEnabled(true)
                .build();               
    }
}

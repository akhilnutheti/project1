package com.karolium.cache.tenant.secrets.impl;

import com.karolium.cache.tenant.config.TenantConfig;
import com.karolium.cache.tenant.secrets.config.TenantSecrets;
import com.karolium.cache.constants.BaseConstants;

import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import com.karolium.cache.tenant.secrets.VaultService;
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
                        BaseConstants.REDIS_HOST,
                        secretNamePrefix,
                        accessKey,
                        secretKey)
                )
                .port(Integer.parseInt(vaultService.retrieveSecret(
                        BaseConstants.REDIS_PORT,
                        secretNamePrefix,
                        accessKey,
                        secretKey)))
                .username(vaultService.retrieveSecret(
                        BaseConstants.REDIS_USERNAME,
                        secretNamePrefix,
                        accessKey,
                        secretKey))
                .password(vaultService.retrieveSecret(
                        BaseConstants.REDIS_PASSWORD,
                        secretNamePrefix,
                        accessKey,
                        secretKey))
                .sslEnabled(true)
                .build();               

       

    }
}

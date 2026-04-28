package com.karolium.metadata.tenant.secrets.impl;

import com.karolium.metadata.tenant.config.TenantConfig;
import com.karolium.metadata.tenant.secrets.config.TenantSecrets;
import com.karolium.metadata.constants.BaseConstants;

import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import com.karolium.metadata.tenant.secrets.VaultService;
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
                .dbUri("jdbc:postgresql://"+
                        vaultService.retrieveSecret(
                                BaseConstants.POSTGRES_HOST,
                                secretNamePrefix,
                                accessKey,
                                secretKey) +
                        ":"+
                        vaultService.retrieveSecret(
                                BaseConstants.POSTGRES_PORT,
                                secretNamePrefix,
                                accessKey,
                                secretKey) +
                        "/"+
                        vaultService.retrieveSecret(
                                BaseConstants.POSTGRES_DBNAME,
                                secretNamePrefix,
                                accessKey,
                                secretKey)
                )
                .dbDDLUser(vaultService.retrieveSecret(
                        BaseConstants.POSTGRES_USERNAME,
                        secretNamePrefix,
                        accessKey,
                        secretKey))
                .dbDDLPassword(vaultService.retrieveSecret(
                        BaseConstants.POSTGRES_PASSWORD,
                        secretNamePrefix,
                        accessKey,
                        secretKey))
                .dbSSLEnabled(Boolean.parseBoolean(vaultService.retrieveSecret(
                        BaseConstants.POSTGRES_SSLENABLED,
                        secretNamePrefix,
                        accessKey,
                        secretKey)))
                .poolName("TenantPool-"+config.getTenantId())
                .dbName(vaultService.retrieveSecret(
                        BaseConstants.POSTGRES_DBNAME,
                        secretNamePrefix,
                        accessKey,
                        secretKey))
                .dbSchemaName(vaultService.retrieveSecret(
                        BaseConstants.POSTGRES_DBSCHEMA,
                        secretNamePrefix,
                        accessKey,
                        secretKey)).build();

    }
}

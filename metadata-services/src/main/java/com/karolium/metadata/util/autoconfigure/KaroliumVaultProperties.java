package com.karolium.metadata.util.autoconfigure;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Configuration Properties for UCBOS Vault Secrets Manager
 *
 * @author Prasanna
 */
@Component
@ConfigurationProperties(prefix = "ucbos.vault")
public class KaroliumVaultProperties {

    /**
     * Vault Name
     */
    private String name;

    /**
     * Vault Storage Type - local or cloud
     */
    private String storageType;

    /**
     * Vault Storage Region - Region in cloud
     */
    private String storageRegion;

    /**
     * Vault Storage Access Key ID - Access Key ID of user in cloud
     */
    private String accessKeyId;

    /**
     * Vault Storage Secret Key - Secret Key of user in cloud
     */
    private String secretKey;

    /**
     * Get Name
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Set name
     *
     * @param name to be set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get storageType
     *
     * @return storageType
     */
    public String getStorageType() {
        return storageType;
    }

    /**
     * Set storageType
     *
     * @param storageType to be set
     */
    public void setStorageType(String storageType) {
        this.storageType = storageType;
    }

    /**
     * Get storageRegion
     *
     * @return storageRegion
     */
    public String getStorageRegion() {
        return storageRegion;
    }

    /**
     * Set storageRegion
     *
     * @param storageRegion to be set
     */
    public void setStorageRegion(String storageRegion) {
        this.storageRegion = storageRegion;
    }

    /**
     * Get accessKeyId
     *
     * @return accessKeyId
     */
    public String getAccessKeyId() {
        return accessKeyId;
    }

    /**
     * Set accessKeyId
     *
     * @param accessKeyId to be set
     */
    public void setAccessKeyId(String accessKeyId) {
        this.accessKeyId = accessKeyId;
    }

    /**
     * Get secretKey
     *
     * @return secretKey
     */
    public String getSecretKey() {
        return secretKey;
    }

    /**
     * Set secretKey
     *
     * @param secretKey to be set
     */
    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    @Override public String toString() {
        return "UcbosVaultProperties{" + "name='" + name + '\'' + ", storageType='" + storageType + '\''
            + ", storageRegion='" + storageRegion + '\'' + ", accessKeyId='" + accessKeyId + '\'' + ", secretKey='"
            + secretKey + '\'' + '}';
    }

}

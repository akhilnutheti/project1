package com.karolium.util.autoconfigure;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Class to hold all the aws s3 properties
 *
 * @author Goutham Thilavakumar
 */
@Component
@ConfigurationProperties(prefix = "ucbos.aws.s3")
public class KaroliumAWSS3Properties {


    /**
     * AWS S3 access key
     */
    private String accessKey;

    /**
     * AWS S3 secret key
     */
    private String secretKey;

    /**
     * AWS S3 region
     */
    private String region;

    /**
     * AWS S3 base prefix
     */
    private String basePrefix;

    /**
     * Method to get access key
     *
     * @return accessKey
     */
    public String getAccessKey() {
        return accessKey;
    }

    /**
     * Method to set access key
     *
     * @param accessKey accessKey
     */
    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    /**
     * Method to get secret key
     *
     * @return secretKey
     */
    public String getSecretKey() {
        return secretKey;
    }

    /**
     * Method to set secret key
     *
     * @param secretKey secretKey
     */
    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    /**
     * Method to get region
     *
     * @return region
     */
    public String getRegion() {
        return region;
    }

    /**
     * Method to set region
     *
     * @param region region
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Method to get base prefix
     *
     * @return basePrefix
     */
    public String getBasePrefix() {
        return basePrefix;
    }

    /**
     * Method to set base prefix
     *
     * @param basePrefix base prefix
     */
    public void setBasePrefix(String basePrefix) {
        this.basePrefix = basePrefix;
    }

    @Override
    public String toString() {
        return "UcbosS3Properties{"
            + "accessKey='" + accessKey + '\''
            + ", secretKey='" + secretKey + '\''
            + ", region='" + region + '\''
            + ", basePrefix='" + basePrefix + '\''
            + '}';
    }
}

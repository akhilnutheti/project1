package com.karolium.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.karolium.util.autoconfigure.KaroliumAWSS3Properties;
import com.karolium.util.autoconfigure.KaroliumProperties;
import com.karolium.util.autoconfigure.KaroliumVaultProperties;
import com.karolium.util.logging.CustomLogger;
import com.karolium.util.logging.LogMarker;

/**
 * Helper Class for Ucbos Util
 *
 * @author Divya
 */
@Component
public class KaroliumConfigProvider {

    private final CustomLogger logger = new CustomLogger(KaroliumConfigProvider.class);

    @Autowired
    private KaroliumProperties karoliumProperties;

    @Autowired
    private KaroliumVaultProperties karoliumVaultProperties;

    @Autowired
    private KaroliumAWSS3Properties karoliumAWSS3Properties;

    /**
     * Method for getting vault name
     *
     * @return vault name
     */
    public String getVaultName() {
        logger.debug(LogMarker.ENTRY, "Retrieving the vault name");

        return KaroliumStringUtils.isEmptyOrNull(karoliumVaultProperties.getName())
            ? "development" : karoliumVaultProperties.getName();
    }

    /**
     * Method for getting vault storage region
     *
     * @return vault storage region name
     */
    public String getVaultStorageRegion() {
        logger.debug(LogMarker.ENTRY, "Retrieving the vault storage region");

        return KaroliumStringUtils.isEmptyOrNull(karoliumVaultProperties.getStorageRegion())
            ? "us-east-1" : karoliumVaultProperties.getStorageRegion();
    }

    /**
     * Method for getting vault access key id
     *
     * @return vault access key id
     */
    public String getVaultAccessKeyId() {
        logger.debug(LogMarker.ENTRY, "Retrieving the vault access key ID");

        return KaroliumStringUtils.isEmptyOrNull(karoliumVaultProperties.getAccessKeyId())
            ? "FbfJjyI!E@lQtpkGxW8B" : karoliumVaultProperties.getAccessKeyId();
    }

    /**
     * Method for getting vault secret key
     *
     * @return vault secret key
     */
    public String getVaultSecretKey() {
        logger.debug(LogMarker.ENTRY, "Retrieving the vault secret key");

        return KaroliumStringUtils.isEmptyOrNull(karoliumVaultProperties.getSecretKey())
            ? "PfzL%9#Vg*vbBwXw927@lZoQx8DpJaN!i7x!SH%b" : karoliumVaultProperties.getSecretKey();
    }

}

package com.karolium.metadata.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.karolium.metadata.constants.UtilConstants;
import com.karolium.metadata.util.autoconfigure.KaroliumProperties;
import com.karolium.metadata.util.autoconfigure.KaroliumVaultProperties;
import com.karolium.metadata.logging.CustomLogger;
import com.karolium.metadata.logging.LogMarker;

/**
 * Helper Class for Ucbos Util
 *
 * @author Divya
 */
@Component
public class KaroliumUtilHelper {

    private final CustomLogger logger = new CustomLogger(KaroliumUtilHelper.class);

    @Autowired
    private KaroliumProperties karoliumProperties;

    @Autowired
    private KaroliumVaultProperties karoliumVaultProperties;

    /**
     * Method for getting ucbos environment name
     *
     * @return environment name
     */
    public String getEnvironment() {
        logger.debug(LogMarker.ENTRY, "Retrieving the UCBOS environment name");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getEnvironment()) ? UtilConstants.ENVIRONMENT
            : karoliumProperties.getEnvironment();
    }

    /**
     * Method for getting ucbos environment name
     *
     * @return environment name for UI
     */
    public String getEnvironmentName() {
        logger.debug(LogMarker.ENTRY, "Retrieving the UCBOS environment name for UI");
        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getEnvironmentName()) ? UtilConstants.ENVIRONMENT
            : karoliumProperties.getEnvironmentName();
    }

    /**
     * Method for retrieving ucbos environment domain
     *
     * @return environment domain for UI
     */
    public String getEnvironmentDomain() {
        logger.debug(LogMarker.ENTRY, "Retrieving the UCBOS domain UI");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getEnvironmentDomain()) ? "http://localhost:4200"
            : karoliumProperties.getEnvironmentDomain();
    }

    /**
     * Method for getting ucbos build version
     *
     * @return build version
     */
    public String getBuildVersion() {
        logger.debug(LogMarker.ENTRY, "Retrieving the UCBOS build version");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getBuildVersion())
            ? "1.0.0" : karoliumProperties.getBuildVersion();
    }


    /**
     * Method for getting Email Signature
     *
     * @return Email Signature
     */
    public String getEmailSignature() {
        logger.debug(LogMarker.ENTRY, "Retrieving the email signature");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getEmailSignature())
            ? "<br/><br/> Thanks & Regards, </br> UCBOS Team" : karoliumProperties.getEmailSignature();
    }

    /**
     * Method for getting Email Disclaimer
     *
     * @return Email Disclaimer
     */
    public String getEmailDisclaimer() {
        logger.debug(LogMarker.ENTRY, "Retrieving the email disclaimer");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getEmailDisclaimer())
            ? "<br/><br/>**This E-Notification was automatically generated."
            + " Please do not reply to this mail.**" : karoliumProperties.getEmailDisclaimer();
    }

    /**
     * Method for getting the Zpl URL
     *
     * @return ZPL Uri
     */
    public String getZplUri() {
        logger.debug(LogMarker.ENTRY, "Retrieving the Zpl URL");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getZplPrinterUri())
            ? "http://api.labelary.com/v1/printers/" : karoliumProperties.getZplPrinterUri();
    }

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
     * Method for getting vault storage type
     *
     * @return vault storage type
     */
    public String getVaultStorageType() {
        logger.debug(LogMarker.ENTRY, "Retrieving the vault storage type");

        return KaroliumStringUtils.isEmptyOrNull(karoliumVaultProperties.getStorageType())
            ? "local" : karoliumVaultProperties.getStorageType();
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

    /**
     * Method for getting http proxy host custom
     *
     * @return http proxy host custom
     */
    public String getHttpProxyHostCustom() {
        logger.debug(LogMarker.ENTRY, "Retrieving the http proxy host custom");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getHttpProxyHostCustom())
            ? UtilConstants.HTTP_PROXY_HOST_CUSTOM : karoliumProperties.getHttpProxyHostCustom();
    }

    /**
     * Method for getting http proxy port custom
     *
     * @return http proxy port custom
     */
    public String getHttpProxyPortCustom() {
        logger.debug(LogMarker.ENTRY, "Retrieving the http proxy port custom");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getHttpProxyPortCustom())
            ? "3128" : karoliumProperties.getHttpProxyPortCustom();
    }

    /**
     * Method to get Email Attachment Location
     *
     * @return Email Attachment Location
     */
    public String getEmailAttachmentLocation() {
        logger.debug(LogMarker.ENTRY, "Retrieving the location of email attachment");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getEmailAttachmentDir()) ? "ucbosemailattachments/"
            : karoliumProperties.getEmailAttachmentDir();
    }

    /**
     * Method to get User Email Id
     *
     * @return userEmailId
     */
    public String getUserEmailId() {
        logger.debug(LogMarker.EXIT, "Retrieving the user email ID");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getUserEmailId())
            ? "defaultappuser@ucbos.com" : karoliumProperties.getUserEmailId();
    }

    /**
     * Method to get User Email Password
     *
     * @return userEmailPassword
     */
    public String getUserEmailPassword() {
        logger.debug(LogMarker.ENTRY, "Retrieving the user email password");

        return KaroliumStringUtils.isEmptyOrNull(karoliumProperties.getUserEmailPassword())
            ? "Ucbos@123" : karoliumProperties.getUserEmailPassword();
    }

}

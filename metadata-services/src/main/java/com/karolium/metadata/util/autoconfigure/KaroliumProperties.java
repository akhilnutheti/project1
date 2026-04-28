package com.karolium.metadata.util.autoconfigure;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Configuration Properties for UCBOS
 *
 * @author pras.prabhakaran@itorizon.com
 */
@Component
@ConfigurationProperties(prefix = "ucbos")
public class KaroliumProperties {

    /**
     * EnvironmentName
     */
    private String environmentName;

    /**
     * Environment
     */
    private String environment;

    /**
     * Environment Domain
     */
    private String environmentDomain;

    /**
     * Build Version
     */
    private String buildVersion;

    /**
     * Zpl Printer Uri
     */
    private String zplPrinterUri;

    /**
     * Email Signature
     */
    private String emailSignature;

    /**
     * Email Disclaimer
     */
    private String emailDisclaimer;

    /**
     * Email Attachment Failed Message
     */
    private String emailAttachmentFailedMessage;

    /**
     * Email Attachment Size Max Connections
     */
    private Integer emailAttachmentSize;

    /**
     * HTTP Proxy Host Custom
     */
    private String httpProxyHostCustom;

    /**
     * HTTP Proxy Port Custom
     */
    private String httpProxyPortCustom;

    /**
     * Email Attachments
     */
    private String emailAttachmentDir;

    /**
     * User Email Id
     */
    private String userEmailId;

    /**
     * User Email Password
     */
    private String userEmailPassword;

    /**
     * Register Email Queue
     */
    private boolean registerEmailListener;

    /**
     * Init Startup Cache
     */
    private boolean initStartUpCache;

    /**
     * Override to update the existing documents
     */
    private boolean override;

    /**
     * AMIL Host url
     */
    private String amilHost;

    /**
     * Cloud Provider
     */
    private String cloudProvider;

    /**
     * Get Environment
     *
     * @return environment
     */
    public String getEnvironment() {
        return environment;
    }

    /**
     * Set environment
     *
     * @param environment to be set
     */
    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    /**
     * @return Environment Domain
     */
    public String getEnvironmentDomain() {
        return environmentDomain;
    }

    /**
     * Method to retrieve Environment Domain
     *
     * @param environmentDomain Environment Domain
     */
    public void setEnvironmentDomain(String environmentDomain) {
        this.environmentDomain = environmentDomain;
    }

    /**
     * Get BuildVersion
     *
     * @return buildVersion
     */
    public String getBuildVersion() {
        return buildVersion;
    }

    /**
     * Set buildVersion
     *
     * @param buildVersion set
     */
    public void setBuildVersion(String buildVersion) {
        this.buildVersion = buildVersion;
    }

    /**
     * Get ZplPrinterUri
     *
     * @return zplPrinterUri
     */
    public String getZplPrinterUri() {
        return zplPrinterUri;
    }

    /**
     * Set zplPrinterUri
     *
     * @param zplPrinterUri to be set
     */
    public void setZplPrinterUri(String zplPrinterUri) {
        this.zplPrinterUri = zplPrinterUri;
    }

    /**
     * Get emailSignature
     *
     * @return emailSignature
     */
    public String getEmailSignature() {
        return emailSignature;
    }

    /**
     * Set emailSignature
     *
     * @param emailSignature to be set
     */
    public void setEmailSignature(String emailSignature) {
        this.emailSignature = emailSignature;
    }

    /**
     * Get Email Disclaimer
     *
     * @return emailDisclaimer
     */
    public String getEmailDisclaimer() {
        return emailDisclaimer;
    }

    /**
     * Set Email Disclaimer
     *
     * @param emailDisclaimer to be set
     */
    public void setEmailDisclaimer(String emailDisclaimer) {
        this.emailDisclaimer = emailDisclaimer;
    }

    /**
     * Get emailAttachmentFailedMessage
     *
     * @return emailAttachmentFailedMessage
     */
    public String getEmailAttachmentFailedMessage() {
        return emailAttachmentFailedMessage;
    }

    /**
     * Set emailAttachmentFailedMessage
     *
     * @param emailAttachmentFailedMessage to be set
     */
    public void setEmailAttachmentFailedMessage(String emailAttachmentFailedMessage) {
        this.emailAttachmentFailedMessage = emailAttachmentFailedMessage;
    }

    /**
     * Set emailAttachmentSize
     *
     * @return emailAttachmentSize
     */
    public Integer getEmailAttachmentSize() {
        return emailAttachmentSize;
    }

    /**
     * Set emailAttachmentSize
     *
     * @param emailAttachmentSize to be set
     */
    public void setEmailAttachmentSize(Integer emailAttachmentSize) {
        this.emailAttachmentSize = emailAttachmentSize;
    }

    /**
     * Get httpProxyHostCustom
     *
     * @return httpProxyHostCustom
     */
    public String getHttpProxyHostCustom() {
        return httpProxyHostCustom;
    }

    /**
     * Set httpProxyHostCustom
     *
     * @param httpProxyHostCustom to be set
     */
    public void setHttpProxyHostCustom(String httpProxyHostCustom) {
        this.httpProxyHostCustom = httpProxyHostCustom;
    }

    /**
     * Get httpProxyPortCustom
     *
     * @return httpProxyPortCustom
     */
    public String getHttpProxyPortCustom() {
        return httpProxyPortCustom;
    }

    /**
     * Set httpProxyPortCustom
     *
     * @param httpProxyPortCustom to be set
     */
    public void setHttpProxyPortCustom(String httpProxyPortCustom) {
        this.httpProxyPortCustom = httpProxyPortCustom;
    }

    /**
     * Get emailAttachmentDir
     *
     * @return emailAttachmentDir
     */
    public String getEmailAttachmentDir() {
        return emailAttachmentDir;
    }

    /**
     * Set emailAttachmentDir
     *
     * @param emailAttachmentDir to be set
     */
    public void setEmailAttachmentDir(String emailAttachmentDir) {
        this.emailAttachmentDir = emailAttachmentDir;
    }

    /**
     * Get userEmailId
     *
     * @return userEmailId
     */
    public String getUserEmailId() {
        return userEmailId;
    }

    /**
     * Set userEmailId
     *
     * @param userEmailId to be set
     */
    public void setUserEmailId(String userEmailId) {
        this.userEmailId = userEmailId;
    }

    /**
     * Get userEmailPassword
     *
     * @return userEmailPassword
     */
    public String getUserEmailPassword() {
        return userEmailPassword;
    }

    /**
     * Set userEmailPassword
     *
     * @param userEmailPassword to be set
     */
    public void setUserEmailPassword(String userEmailPassword) {
        this.userEmailPassword = userEmailPassword;
    }

    /**
     * Gets email listener.
     *
     * @return the register email listener
     */
    public boolean getRegisterEmailListener() {
        return registerEmailListener;
    }

    /**
     * Sets email listener.
     *
     * @param registerEmailListener the register email listener
     */
    public void setRegisterEmailListener(boolean registerEmailListener) {
        this.registerEmailListener = registerEmailListener;
    }

    /**
     * Method to get init start up cache
     *
     * @return the init start up cache
     */
    public boolean getInitStartUpCache() {
        return initStartUpCache;
    }

    /**
     * Method to set init start up cache
     *
     * @param initStartUpCache initStartUpCache
     */
    public void setInitStartUpCache(boolean initStartUpCache) {
        this.initStartUpCache = initStartUpCache;
    }

    /**
     * Method to get is override
     *
     * @return is override
     */
    public boolean isOverride() {
        return override;
    }

    /**
     * Method to set override
     *
     * @param override override
     */
    public void setOverride(boolean override) {
        this.override = override;
    }

    /**
     * Method to get environment name for UI
     *
     * @return environmentName environment name
     */
    public String getEnvironmentName() {
        return environmentName;
    }

    /**
     * Method to set environment name for UI
     *
     * @param environmentName environment name
     */
    public void setEnvironmentName(String environmentName) {
        this.environmentName = environmentName;
    }

    /**
     * Method to get amil host
     *
     * @return host
     */
    public String getAmilHost() {
        return amilHost;
    }

    /**
     * Method to set amil host.
     *
     * @param amilHost amil host
     */
    public void setAmilHost(String amilHost) {
        this.amilHost = amilHost;
    }

    /**
     * Method to get cloudProvider
     *
     * @return cloudProvider
     */
    public String getCloudProvider() {
        return cloudProvider;
    }

    /**
     * Method to set vaultProvider
     *
     * @param cloudProvider Value for vaultProvider
     */
    public void setCloudProvider(String cloudProvider) {
        this.cloudProvider = cloudProvider;
    }

    @Override
    public String toString() {
        return "UcbosProperties ["
            + "environmentName=" + environmentName
            + "environmentDomain=" + environmentDomain
            + ", environment=" + environment
            + ", buildVersion=" + buildVersion
            + ", zplPrinterUri=" + zplPrinterUri
            + ", emailSignature=" + emailSignature
            + ", emailDisclaimer=" + emailDisclaimer
            + ", emailAttachmentFailedMessage=" + emailAttachmentFailedMessage
            + ", emailAttachmentSize=" + emailAttachmentSize
            + ", httpProxyHostCustom=" + httpProxyHostCustom
            + ", httpProxyPortCustom=" + httpProxyPortCustom
            + ", emailAttachmentDir=" + emailAttachmentDir
            + ", userEmailId=" + userEmailId
            + ", userEmailPassword=" + userEmailPassword
            + ", registerEmailListener=" + registerEmailListener
            + ", initStartUpCache=" + initStartUpCache
            + ", override=" + override
            + ", amilHost=" + amilHost
            + ", cloudProvider=" + cloudProvider
            + "]" + super.toString();
    }

}

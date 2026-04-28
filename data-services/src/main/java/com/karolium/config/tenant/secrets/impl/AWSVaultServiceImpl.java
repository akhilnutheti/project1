package com.karolium.config.tenant.secrets.impl;

import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.amazonaws.auth.SystemPropertiesCredentialsProvider;
import com.amazonaws.services.secretsmanager.AWSSecretsManager;
import com.amazonaws.services.secretsmanager.AWSSecretsManagerClientBuilder;
import com.amazonaws.services.secretsmanager.model.CreateSecretRequest;
import com.amazonaws.services.secretsmanager.model.DescribeSecretRequest;
import com.amazonaws.services.secretsmanager.model.DescribeSecretResult;
import com.amazonaws.services.secretsmanager.model.GetSecretValueRequest;
import com.amazonaws.services.secretsmanager.model.GetSecretValueResult;
import com.amazonaws.services.secretsmanager.model.PutSecretValueRequest;
import com.amazonaws.services.secretsmanager.model.ResourceNotFoundException;
import com.karolium.config.tenant.secrets.VaultService;
import com.karolium.util.KaroliumConfigProvider;
import com.karolium.util.logging.CustomLogger;
import com.karolium.util.logging.LogMarker;

import jakarta.annotation.PostConstruct;


/**
 * AWS Implementation of Vault Service
 *
 * @author Bipin, Prasanna, Vikram, Shivling
 */
@Component

public class AWSVaultServiceImpl implements VaultService {

    private final CustomLogger logger = new CustomLogger(AWSVaultServiceImpl.class);

    private static final String AWS_ACCESS_KEY_ID = "aws.accessKeyId";

    private static final String AWS_SECRET_KEY = "aws.secretKey";

    private static final String EMPTY_STRING = "";

    @Autowired
    KaroliumConfigProvider karoliumConfigProvider;

    @PostConstruct
    public void init() throws Exception {

    }
    @Override
    public void addSecret(Map<String, String> keyValueMap, String companyCode) throws ParseException {

        logger.debug(LogMarker.ENTRY, "Adding Secret with Key {} and Company Code {}", keyValueMap, companyCode);

        if (this.secretExists(companyCode)) {

            this.updateSecret(keyValueMap, companyCode);

        } else {

            this.createSecret(keyValueMap, companyCode);

        }

        logger.debug(LogMarker.EXIT, "Added Secret with Key {} and Company Code {}", keyValueMap, companyCode);

    }

    @Override
    public String retrieveSecret(String key, String companyCode) throws ParseException {
        logger.debug(LogMarker.ENTRY, "Retrieving value for key {} and company code {}", key, companyCode);

        String secretName = this.getSecretName(companyCode);

        AWSSecretsManager client = this.getSecretsManager();

        GetSecretValueRequest request = new GetSecretValueRequest().withSecretId(secretName);

        GetSecretValueResult result = client.getSecretValue(request);

        JSONParser parser = new JSONParser();

        JSONObject resultObject = (JSONObject) parser.parse(result.getSecretString());

        if (resultObject == null || resultObject.get(key) == null) {

            logger.debug("Failed to retrieve value for key {} and company code {}", key, companyCode);

            /* Since the resultObject will return null when the environment is changed, we are returning an empty
            string rather than Handling Exception when secrets are not available in vault.*/
            return EMPTY_STRING;

        } else {

            logger.debug(LogMarker.EXIT, "Retrieved value for key {} and company code {}", key, companyCode);
            return resultObject.get(key).toString();
        }
    }

    @Override
    public String retrieveSecret(String key, String companyCode,String accesskey, String secretKey) throws ParseException {
        logger.debug(LogMarker.ENTRY, "Retrieving value for key {} and company code {}", key, companyCode);

        String secretName = this.getSecretName(companyCode);

        AWSSecretsManager client = this.getSecretsManager(accesskey,secretKey);

        GetSecretValueRequest request = new GetSecretValueRequest().withSecretId(companyCode);

        GetSecretValueResult result = client.getSecretValue(request);

        JSONParser parser = new JSONParser();

        JSONObject resultObject = (JSONObject) parser.parse(result.getSecretString());

        if (resultObject == null || resultObject.get(key) == null) {

            logger.debug("Failed to retrieve value for key {} and company code {}", key, companyCode);

            /* Since the resultObject will return null when the environment is changed, we are returning an empty
            string rather than Handling Exception when secrets are not available in vault.*/
            return EMPTY_STRING;

        } else {

            logger.debug(LogMarker.EXIT, "Retrieved value for key {} and company code {}", key, companyCode);
            return resultObject.get(key).toString();
        }
    }

    /**
     * Method to create a secret and store into vault
     *
     * @param keyValueMap Map of key values to store in the vault
     * @param companyCode Company code to form secret name
     */
    private void createSecret(Map<String, String> keyValueMap, String companyCode) {

        logger.debug(LogMarker.ENTRY, "Creating Secret with Key {} and Company Code {}", keyValueMap, companyCode);

        String secretName = this.getSecretName(companyCode);

        AWSSecretsManager client = this.getSecretsManager();

        // Creating a JSONObject object
        JSONObject jsonObject = new JSONObject();

        for (Map.Entry<String, String> tempKeyValue : keyValueMap.entrySet()) {

            jsonObject.put(tempKeyValue.getKey(), tempKeyValue.getValue());

        }

        CreateSecretRequest request = new CreateSecretRequest().withName(secretName)
                .withSecretString(jsonObject.toString());

        client.createSecret(request);

        logger.debug(LogMarker.EXIT, "Successfully Created Secret with Key");

    }

    /**
     * Method to update a existing secret in vault
     *
     * @param keyValueMap Map of key values to store in the vault
     * @param companyCode Company code to form secret name
     * @throws ParseException Exception to be thrown
     */
    private void updateSecret(Map<String, String> keyValueMap, String companyCode) throws ParseException {
        logger.debug(LogMarker.ENTRY, "Updating secret with keyValue map {} and Company Code {}",
                keyValueMap, companyCode);

        String secretName = this.getSecretName(companyCode);

        AWSSecretsManager client = this.getSecretsManager();

        GetSecretValueRequest request = new GetSecretValueRequest().withSecretId(secretName);

        GetSecretValueResult result = client.getSecretValue(request);

        JSONObject secretObject = (JSONObject) new JSONParser().parse(result.getSecretString());

        for (Map.Entry<String, String> tempKeyValue : keyValueMap.entrySet()) {

            secretObject.put(tempKeyValue.getKey(), tempKeyValue.getValue());

        }

        PutSecretValueRequest putRequest = new PutSecretValueRequest().withSecretId(secretName)
                .withSecretString(secretObject.toString());

        client.putSecretValue(putRequest);

        logger.debug(LogMarker.EXIT, "Successfully updated secret with key");
    }

    /**
     * Method to check whether a secret exists in the vault This is essential before adding key value to a secret
     *
     * @param companyCode Company code to form secret name
     * @return true if secret exists and false if not
     */
    private boolean secretExists(String companyCode) {

        logger.debug(LogMarker.ENTRY, "Checking whether secret exists for Company Code {}", companyCode);

        String secretName = this.getSecretName(companyCode);

        AWSSecretsManager client = this.getSecretsManager();

        try {

            DescribeSecretRequest request = new DescribeSecretRequest().withSecretId(secretName);

            DescribeSecretResult result = client.describeSecret(request);

            logger.debug(LogMarker.EXIT, "Secret exists for Company Code {}", companyCode);

            return !StringUtils.isEmpty(result) && !StringUtils.isEmpty(result.getName())
                    && result.getName().equalsIgnoreCase(secretName);

        } catch (ResourceNotFoundException rnf) {

            logger.debug(LogMarker.EXIT, "Secret does not exist with Secret Name {}, Exception", secretName, rnf);

            return false;
        }

    }

    /**
     * Method to form the Secret Name
     *
     * @param companyCode Company Code to form the Secret Name
     * @return Name of the Secret
     */
    private String getSecretName(String companyCode) {

        logger.debug(LogMarker.ENTRY, "Forms the Secret name with Company Code {}", companyCode);
        return companyCode + "_" + karoliumConfigProvider.getVaultName();

    }

    /**
     * Method to retrieve AWSSecretsManager
     *
     * @return AWSSecretsManager
     */
    private AWSSecretsManager getSecretsManager() {

        logger.debug(LogMarker.ENTRY, "Retrieving AWS Secrets Manager");

        String region = karoliumConfigProvider.getVaultStorageRegion();

        SystemPropertiesCredentialsProvider systemPropertiesCredentialsProvider =
                new SystemPropertiesCredentialsProvider();

        System.setProperty(AWS_ACCESS_KEY_ID, karoliumConfigProvider.getVaultAccessKeyId());
        System.setProperty(AWS_SECRET_KEY, karoliumConfigProvider.getVaultSecretKey());

        logger.debug(LogMarker.EXIT, "Retrieved AWS Secrets Manager");

        return AWSSecretsManagerClientBuilder.standard().withRegion(region).withCredentials(
                systemPropertiesCredentialsProvider).build();
    }

    /**
     * Method to retrieve AWSSecretsManager
     *
     * @return AWSSecretsManager
     */
    private AWSSecretsManager getSecretsManager(String accesskey, String secretKey) {

        logger.debug(LogMarker.ENTRY, "Retrieving AWS Secrets Manager");

        String region = karoliumConfigProvider.getVaultStorageRegion();

        SystemPropertiesCredentialsProvider systemPropertiesCredentialsProvider =
                new SystemPropertiesCredentialsProvider();

        System.setProperty(AWS_ACCESS_KEY_ID, accesskey);
        System.setProperty(AWS_SECRET_KEY, secretKey);

        logger.debug(LogMarker.EXIT, "Retrieved AWS Secrets Manager");

        return AWSSecretsManagerClientBuilder.standard().withRegion(region).withCredentials(
                systemPropertiesCredentialsProvider).build();
    }



}
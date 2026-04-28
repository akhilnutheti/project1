package com.karolium.metadata.tenant.secrets;


import java.util.Map;

import org.json.simple.parser.ParseException;

/**
 *
 * Vault Service
 *
 * @author Bipin, Prasanna, Vikram
 */
public interface VaultService {

    /**
     * Method to add a secret to the vault and add key value pair to the secret
     * will check whether the secret already exists
     * If not exists, then creates a secret and adds a key value pair If exists, the it will adds a key value pair
     * If the key value pair already exists, it updates the key value pair
     *
     * @param keyValueMap Map of key values to store in the vault
     * @param companyCode Company code to form secret name
     * @throws ParseException Exception to be thrown on failure
     */
    void addSecret(Map<String, String> keyValueMap, String companyCode) throws ParseException;

    /**
     * Method to retrieve existing value from vault for a given key
     *
     * @param key Key to retrieve the value from vault
     * @param companyCode Company code to form secret name
     * @return Value for given key to be retrieved from the vault manager
     * @throws ParseException Exception to be thrown on failure
     */
    String retrieveSecret(String key, String companyCode) throws ParseException;

    /**
     * Method to retrieve existing value from vault for a given key
     *
     * @param key         Key to retrieve the value from vault
     * @param companyCode Company code to form secret name
     * @param secretKey
     * @return Value for given key to be retrieved from the vault manager
     * @throws ParseException Exception to be thrown on failure
     */
    default String retrieveSecret(String key, String companyCode, String secretKey) throws ParseException {
        return retrieveSecret(key, companyCode, null, secretKey);
    }

    /**
     * Method to retrieve existing value from vault for a given key
     *
     * @param key Key to retrieve the value from vault
     * @param companyCode Company code to form secret name
     * @return Value for given key to be retrieved from the vault manager
     * @throws ParseException Exception to be thrown on failure
     */
    String retrieveSecret(String key, String companyCode,String accesskey, String secretKey) throws ParseException;

}

package com.karolium.cache.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.karolium.cache.constants.BaseConstants;
import com.karolium.cache.logging.LogMarker;
import com.karolium.cache.service.CacheService;
import com.karolium.cache.tenant.secrets.VaultService;
import com.karolium.cache.util.KaroliumStringUtils;
import com.karolium.cache.util.KaroliumUtilHelper;
import com.karolium.cache.constants.CacheConstants;



/**
 * Service Implementation methods for Redis Caching
 *
 * @author Prasad Kadoor
 */
@Validated
@Component
public class CacheServiceImpl implements CacheService {

    private final Logger logger = LoggerFactory.getLogger(CacheServiceImpl.class);

    @Autowired
    private VaultService vaultService;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    private KaroliumUtilHelper karoliumUtilHelper;


    private static final Lock SCAN_LOCK = new ReentrantLock();

    public static final String AES_ALGO = "AES/GCM/NoPadding";
    public static final int IV_LENGTH = 12;
    public static final int TAG_LENGTH = 128;

    @Override
    public void set(Object value, String companyCode, String serviceName, String username,
                    List<String> objectNames, boolean isPermanent)  {
        set(value, generateKey(username, companyCode, serviceName, objectNames),isPermanent);

    }

    @Async
    @Override
    public void set(Object value, String key,boolean isPermanent){
        //TODO It should be Tenant code and should be from Thread Local
        //TODO Hierarchy should be Tenant/<level(nothing or tenant level/user level/role level/usergroup level/legal entity) >
        if (redisTemplate != null) {
            try {
                redisTemplate.opsForValue().set(key, value.toString(), isPermanent? 0: 1);//TODO change to toJson
            } catch(Exception e) {
                logger.error("Failed to put Key {} in Cache",key,e);
            }
        } //TODO refactor properly
    }


    @Override
    public <T> T get(String companyCode, String username, String serviceName, List<String> objectNames,
                          Class<T> type) {
        return get(generateKey(username, companyCode, serviceName, objectNames), type);
    }

    @Override
    public <T> T get(String key,Class<T> type) {
        if (redisTemplate == null) {
            return null;
        }
        logger.debug("Retrieving cache value for key: {}",key);

        String cachedValue = null;

        try {
            if (hasKey(key)) {
                cachedValue = redisTemplate.opsForValue().get(key);
            }
        } catch (Exception e) {
            logger.debug("Failed to fetch value from Redis for key={}. Error: {}", key, e.getMessage());
            return null;
        }

        if (cachedValue == null) {
            logger.debug("Cache miss for key={}", key);
            return null;
        }
        logger.debug("Cache Hit for key={}", key);
        try {
            return new ObjectMapper().readValue(cachedValue, type);
        } catch (Exception e) {
            logger.error("Deserialization failed for Key {}" ,key, e);
            return null;
        }
    }

    @Override
    public boolean delete(String companyCode, String username, String serviceName, List<String> objectNames) {
        return delete(generateKey(username, companyCode, serviceName, objectNames));
    }

    @Override
    public boolean hasKey(String companyCode, String username, String serviceName, List<String> objectNames) {
         return hasKey(generateKey(username, companyCode, serviceName, objectNames));
    }
    @Override
    public boolean hasKey(String key) {
        if(redisTemplate == null){
            return false;
        }
        boolean retval  = false;
        try {
            retval = redisTemplate.hasKey(key);
        }catch(Exception e){
            logger.error("Failed to check for hasKey for Key {}", key, e);
        }
        return retval;
    }



    @Async
    @Override
    public boolean delete(String key) {
        if(redisTemplate == null) {
            return false;
        }

        try{
            return redisTemplate.delete(key);
        } catch (Exception e) {
            logger.error("Failed to Evict Key {}", key, e);
            return false;
        }

    }

    @Async
    @Override
    public void deleteByPattern(String tenantId, String pattern) {
        // 1. Scan for keys (non-blocking)
        ScanOptions options = ScanOptions.scanOptions().match(pattern).count(1000).build();

        try (Cursor<byte[]> cursor = redisTemplate.getConnectionFactory().getConnection().scan(options)) {
            List<byte[]> keysToDelete = new ArrayList<>();
            while (cursor.hasNext()) {
                keysToDelete.add(cursor.next());
            }

            // 2. Delete keys in a single batch (pipelined)
            if (!keysToDelete.isEmpty()) {
                redisTemplate.executePipelined((RedisCallback<Object>) connection -> {
                    keysToDelete.forEach(connection::del);
                    return null;
                });
            }
        }
    }



    /**
     * Generate cache key based on the provided cache namespace and attributes.
     *
     * @param username username
     * @param companyCode company code to form key
     * @param serviceName service name to form key
     * @param objectNames objectNames to form key
     * @return generated cache key
     */
    public String generateKey(String username, String companyCode, String serviceName, List<String> objectNames) {

        logger.debug(LogMarker.ENTRY, "Generating cache key with companyCode={}, service={}, objectIdentifier={}",
                companyCode, serviceName, objectNames);

        StringBuilder key = new StringBuilder();

        if (KaroliumStringUtils.isEmptyOrNull(companyCode)) {
            key.append(BaseConstants.ASTERISK);
        } else {
            key.append(companyCode);
        }

        if (!KaroliumStringUtils.isEmptyOrNull(karoliumUtilHelper.getEnvironment())) {
            key.append(BaseConstants.COLON).append(karoliumUtilHelper.getEnvironment());
        }

        if (!KaroliumStringUtils.isEmptyOrNull(username)) {
            key.append(BaseConstants.COLON).append(username);
        } else {
            key.append(BaseConstants.COLON).append(CacheConstants.SYSTEM);
        }

        if (KaroliumStringUtils.isEmptyOrNull(serviceName)) {
            key.append(BaseConstants.COLON).append(BaseConstants.ASTERISK);
        } else {
            key.append(BaseConstants.COLON).append(serviceName);
        }

        if (KaroliumStringUtils.isCollectionEmptyOrNull(objectNames)) {
            key.append(BaseConstants.COLON).append(BaseConstants.ASTERISK);
        } else {
            objectNames.forEach(objectName -> key.append(BaseConstants.COLON).append(objectName));
        }

        logger.debug(LogMarker.EXIT, "Generated cache key: {}", key);

        return key.toString();
    }

}

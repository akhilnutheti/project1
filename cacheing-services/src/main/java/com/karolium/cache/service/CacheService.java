package com.karolium.cache.service;

import java.time.Duration;
import java.util.List;
import java.util.Map;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.scheduling.annotation.Async;

/**
 * Service methods for Caching
 *
 * @author Jai Prakash
 */
public interface CacheService {

    void set(Object value, String companyCode, String serviceName, String username,
             List<String> objectNames, boolean isPermanent);

    void set(Object value,String key, boolean isPermanent);

    boolean delete(String companyCode, String username, String serviceName, List<String> objectNames);

    boolean delete(String formattedKey);

    boolean hasKey(String companyCode, String username, String serviceName, List<String> objectNames);

    boolean hasKey(String key);


    <T> T get(String companyCode, String username, String serviceName,
                            List<String> objectNames, Class<T> type) ;

    <T> T get(String key, Class<T> type) ;

    @Async
    void deleteByPattern(String tenantId, String pattern);
}

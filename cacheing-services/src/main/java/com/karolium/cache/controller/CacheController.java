package com.karolium.cache.controller;

import java.net.http.HttpHeaders;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karolium.cache.exceptions.*;
import com.karolium.cache.logging.LogMarker;
import com.karolium.cache.service.CacheService;

/**
 * Controller class to clear redis cache
 *
 * @author Lakshmeesh Achar, Jai Prakash, Sudha Niralagi
 */
@Validated
@RestController
@RequestMapping("/i/cache")
public class CacheController {

    private final Logger logger = LoggerFactory.getLogger(CacheController.class);

    @Autowired
    private CacheService cacheService;


    /**
     * Method to get redis cache
     *
     * @param key retrieved to clear cache for company
     * @return map of cache
     * @throws ServiceException to be thrown on failure
     */
    @GetMapping
    public ResponseEntity<Object> get(@RequestParam(value = "key") String key)
            throws ServiceException {

        logger.info(LogMarker.ENTRY, "Retrieve redis cache for company code {}", key);

        return ResponseEntity.ok(cacheService.get(key, Object.class));

    }

    /**
     * Method to clear redis cache
     *
     * @param tenantId retrieved to clear cache for tenantId
     * @throws ServiceException to be thrown on failure
     */
    @RequestMapping(method = RequestMethod.DELETE, value = "/{tenantId}")
    public void deleteByPattern(@RequestParam(value = "key") String key,
                                @PathVariable(value = "tenantId") String tenantId)
            throws ServiceException {

        logger.info(LogMarker.ENTRY, "Clearing cache for tenantId {}", tenantId);

        cacheService.deleteByPattern(tenantId, key);

    }

    /**
     * Method to clear redis cache
     *
     * @param key retrieved to put cache for company
     * @throws ServiceException to be thrown on failure
     */
    @PutMapping
    public void set(@RequestParam(value = "key") String key,
                    @Valid @RequestBody String requestBody)
            throws ServiceException {

        logger.info(LogMarker.ENTRY, "setting cache for key {}", key);

        cacheService.set(requestBody,key,true);

    }

}
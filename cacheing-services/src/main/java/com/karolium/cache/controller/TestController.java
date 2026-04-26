package com.karolium.cache.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.netflix.ribbon.RibbonClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

/**
 * Controller class to
 *
 * @author Prasad Kadoor
 */
@Validated
@RestController
@RequestMapping("/i/test")
@RibbonClient(name = "metadata-services")
public class TestController {

    private final Logger logger = LoggerFactory.getLogger(TestController.class);

    private final RestTemplate restTemplate;

    @Value("${metadata-services-api}")
    String metadataServiceApi;


    public TestController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    @CircuitBreaker(name = "metadata-services", fallbackMethod = "fallback")
    //@TimeLimiter(name = "metadata-services")
    @GetMapping
    public String getMetadata() {

        return restTemplate.getForObject(
                "http://metadata-services/i/metadata",
                String.class
        );
    }

    private String fallback(Throwable ex) {
        return restTemplate.getForObject(
                metadataServiceApi,
                String.class
        );
    }
}
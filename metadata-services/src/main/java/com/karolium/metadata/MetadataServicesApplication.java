package com.karolium.metadata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MetadataServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(MetadataServicesApplication.class, args);
	}

}

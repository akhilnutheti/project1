package com.karolium.metadata.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * CORS configuration — allows the Angular UI (localhost:4200 in dev,
 * production domain in prod) to call Spring Boot APIs.
 *
 * allowedHeaders includes X-Tenant-ID so Angular can send it freely.
 * exposedHeaders includes X-Tenant-ID so Angular can read it from responses.
 *
 * Set ucbos.cors.allowed-origins in application.properties:
 *   Dev:  http://localhost:4200
 *   Prod: https://your-app.example.com
 *
 * @author Sateesh patil
 */
@Configuration
public class CorsConfig {

    @Value("${ucbos.cors.allowed-origins:http://localhost:4200}")
    private String allowedOrigins;

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // Angular UI origins — comma-separated in properties if multiple
        config.setAllowedOrigins(List.of(allowedOrigins.split(",")));

        // Methods Angular needs
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));

        // Allow Authorization + X-Tenant-ID + Content-Type from Angular
        config.setAllowedHeaders(List.of(
            "Authorization",
            "X-Tenant-ID",
            "Content-Type",
            "Accept"
        ));

        // Expose X-Tenant-ID in responses so Angular can read it if needed
        config.setExposedHeaders(List.of("X-Tenant-ID"));

        // Allow cookies / credentials (needed if you use cookie-based sessions)
        config.setAllowCredentials(true);

        // Cache preflight for 1 hour
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
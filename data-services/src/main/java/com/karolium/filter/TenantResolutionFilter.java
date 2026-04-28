package com.karolium.filter;

import java.io.IOException;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.karolium.config.tenant.context.TenantContext;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 1)
@Slf4j
public class TenantResolutionFilter extends OncePerRequestFilter {

    static final String HEADER_TENANT_ID = "X-Tenant-Id";
    static final String HEADER_ENV       = "X-Env";
    static final String HEADER_USERNAME  = "X-Username";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
        HttpServletResponse response,
        FilterChain chain)
        throws ServletException, IOException {

        try {

            String tenantId = extractRequired(request, HEADER_TENANT_ID);
            String env      = extractRequired(request, HEADER_ENV);
            String username = extractRequired(request, HEADER_USERNAME);

            TenantContext.setTenantId(tenantId);
            TenantContext.setUsername(username);
            TenantContext.setEnv(env);

            log.debug("TenantContext set: tenant={}, env={}, user={}", tenantId, env, username);
            chain.doFilter(request, response);

        } catch (IllegalArgumentException e) {

            log.warn("Missing or invalid request header: {}", e.getMessage());
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } finally {
            TenantContext.clear();
        }
    }

    private String extractRequired(HttpServletRequest request, String headerName) {
        String value = request.getHeader(headerName);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Required header missing: " + headerName);
        }
        return value;
    }
}
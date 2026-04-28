package com.karolium.metadata.interceptor;


import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.karolium.metadata.constants.CoreConstants;
import com.karolium.metadata.exception.TenantNotFoundException;
import com.karolium.metadata.exception.UserNotFoundException;
import com.karolium.metadata.tenant.context.TenantContext;
import com.karolium.metadata.tenant.datasource.TenantDataSourceRegistry;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Spring MVC interceptor that runs before every controller method
 * mapped under /ucbos/metadata/**.
 *
 * <h2>What it does</h2>
 * <ol>
 *   <li>Checks that the X-Tenant-ID header is present and non-blank.
 *       Throws {@link TenantNotFoundException} (→ 400) if not.</li>
 * </ol>
 *
 * <h2>What it does NOT do</h2>
 * <p>It does not set {@code TenantContext} — that is already done by
 * {@code TenantResolutionFilter} which runs earlier in the chain at
 * {@code Ordered.HIGHEST_PRECEDENCE + 1}. By the time this interceptor
 * runs, {@code TenantContext.getTenantId()} is already populated if
 * the header was present.</p>
 *
 * <h2>Why validate against TenantPoolRegistry?</h2>
 * <p>{@code TenantPoolRegistry} is the single source of truth for active
 * tenants — a pool only exists there if the tenant was successfully
 * provisioned and its schema exists in Aurora. This means validation
 * is free (ConcurrentHashMap lookup) and always accurate.</p>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TenantValidationInterceptor implements HandlerInterceptor {

    private final TenantDataSourceRegistry tenantDataSourceRegistry;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        // ── 0. Allow CORS preflight requests to pass through ─────────────
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String tenantId = request.getHeader(CoreConstants.TENANT_HEADER); 
        String env = request.getHeader(CoreConstants.ENV_HEADER);
        String username = request.getHeader(CoreConstants.USERNAME);

        // ── 1. Header must contain X-Tenant-ID ───────────────────────────
        if (tenantId == null || tenantId.isBlank()) {
            log.warn("Request rejected — missing X-Tenant-ID: {} {}",
                request.getMethod(), request.getRequestURI());
            throw new TenantNotFoundException(tenantId);
        }

        // ── 2. Header must contain X-Username ───────────────────────────
        if (username == null || username.isBlank()) {
            log.warn("Request rejected — missing Username: {} {}",
                request.getMethod(), request.getRequestURI());
            throw new UserNotFoundException(username);
        }

        String trimmedTenantId = tenantId.trim();

        // ── 3. Tenant must have an active registered pool ────────────────────
        // TenantPoolRegistry.isPoolRegistered() is a ConcurrentHashMap.containsKey()
        // — O(1), no DB call, always reflects current live state.
        if (!tenantDataSourceRegistry.isPoolRegistered(trimmedTenantId)) {
            log.warn("Request rejected — unknown tenant [{}]: {} {}",
                trimmedTenantId, request.getMethod(), request.getRequestURI());
            throw new TenantNotFoundException(tenantId);
        }

        // ── 4. User must be valid and present in db ────────────────────
        //TODO Need to validate user exists

        log.debug("Tenant validated [{}]: {} {}",
            trimmedTenantId, request.getMethod(), request.getRequestURI());

        TenantContext.setTenantId(tenantId);
        TenantContext.setUsername(username);
        TenantContext.setEnv(env);

        // Returning true allows the request to proceed to the controller.
        return true;
    }
}

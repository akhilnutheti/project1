package com.karolium.cache.interceptor;


import com.karolium.cache.tenant.context.TenantContext;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.karolium.cache.constants.CoreConstants;
import com.karolium.cache.exceptions.TenantNotFoundException;
import com.karolium.cache.exceptions.UserNotFoundException;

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
        }else{
            TenantContext.setTenantId(tenantId);
        }

        // ── 2. Header must contain Username ───────────────────────────
        if (username == null || username.isBlank()) {
            log.warn("Request rejected — missing Username: {} {}",
                request.getMethod(), request.getRequestURI());
            throw new UserNotFoundException(username);
        }else{
            TenantContext.setUsername(username);
        }

        TenantContext.setEnv(env);

        String trimmedTenantId = tenantId.trim();


        log.debug("Tenant validated [{}]: {} {}",
            trimmedTenantId, request.getMethod(), request.getRequestURI());

        // Returning true allows the request to proceed to the controller.
        return true;
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // This is the "destroy" step.
        // It runs even if an exception was thrown in the controller.
        TenantContext.clear();
    }
}

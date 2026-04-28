package com.karolium.config.tenant.context;

/**
 * Holds the current tenant's schemaName in a ThreadLocal. Set by TenantResolutionFilter on every HTTP request. Cleared
 * in the finally block after request completes.
 * Usage: TenantContext.setTenantId("clienta_prod"); String schema = TenantContext.getTenantId();
 * TenantContext.clear();
 * @author Sateesh patil
 */

public final class TenantContext {

    private static final ThreadLocal<String> CURRENT_TENANT  = new ThreadLocal<>();
    private static final ThreadLocal<String> CURRENT_USER    = new ThreadLocal<>();
    private static final ThreadLocal<String> CURRENT_ENV    = new ThreadLocal<>();

    // ── Tenant ────────────────────────────────────────────────────────────────
    public static void setTenantId(String tenantId) {
        CURRENT_TENANT.set(tenantId);
    }

    public static String getTenantId() {
        return CURRENT_TENANT.get();
    }

    // ── Env ────────────────────────────────────────────────────────────────
    public static void setEnv(String env) {
        CURRENT_ENV.set(env);
    }

    public static String getEnv() {
        return CURRENT_ENV.get();
    }

    // ── Username ──────────────────────────────────────────────────────────────
    public static void setUsername(String username) {
        CURRENT_USER.set(username);
    }

    public static String getUsername() {
        return CURRENT_USER.get();
    }

    // ── Lifecycle ─────────────────────────────────────────────────────────────
    public static void clear() {
        CURRENT_TENANT.remove();
        CURRENT_USER.remove();
        CURRENT_ENV.remove();
    }
}

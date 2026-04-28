package com.karolium.metadata.context;

/**
 * Holds the current request's JWT Authorization header in a ThreadLocal. Set by TenantResolutionFilter on every HTTP
 * request alongside TenantContext. Cleared in the finally block after the request completes.
 * Stores the full header value including "Bearer " prefix so it can be forwarded as-is to outgoing internal HTTP calls
 * in EntityDefinitionClient.
 * Usage: AuthContext.setToken("Bearer eyJhbGc..."); String token = AuthContext.getToken();  // → "Bearer eyJhbGc..."
 * AuthContext.clear();
 *
 * @author Sateesh patil
 */
public final class AuthContext {

    private static final ThreadLocal<String> CURRENT_TOKEN = new ThreadLocal<>();

    private AuthContext() {
    }

    public static void setToken(String authorizationHeader) {
        CURRENT_TOKEN.set(authorizationHeader);
    }

    public static String getToken() {
        return CURRENT_TOKEN.get();
    }

    public static void clear() {
        CURRENT_TOKEN.remove();
    }
}
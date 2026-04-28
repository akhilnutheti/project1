package com.karolium.aspect;

import org.hibernate.Session;

/**
 * Thread-local holder for the ambient Hibernate Session opened by
 * {@link DynamicCrudTransactionAspect}.
 *
 * Lifecycle:
 *  - {@code bind(session)}   called by the aspect before proceeding.
 *  - {@code unbind()}        called in the aspect's finally block — always.
 *  - {@code getSession()}    called by DynamicCrudServiceImpl.openSession()
 *                            to participate in the ambient session rather than
 *                            opening a new one.
 *
 * If no ambient session exists (direct service call, integration tests),
 * {@code getSession()} returns {@code null} and the service falls back to
 * opening its own session — no breaking change.
 */
public final class TransactionContext {

    private static final ThreadLocal<Session> CURRENT_SESSION = new ThreadLocal<>();

    private TransactionContext() {}

    public static void bind(Session session) {
        CURRENT_SESSION.set(session);
    }

    public static void unbind() {
        CURRENT_SESSION.remove();
    }

    /**
     * Returns the ambient session bound by the aspect, or {@code null} if
     * this thread is not running inside an aspect-managed transaction.
     */
    public static Session getSession() {
        return CURRENT_SESSION.get();
    }

    /** Convenience: true when a controller-level transaction is active. */
    public static boolean isActive() {
        return CURRENT_SESSION.get() != null;
    }
}
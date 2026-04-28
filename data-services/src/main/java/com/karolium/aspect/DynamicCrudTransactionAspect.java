package com.karolium.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Component;

import com.karolium.config.tenant.context.TenantContext;
import com.karolium.config.tenant.persistence.TenantSessionFactoryRegistry;
import com.karolium.util.logging.CustomLogger;

/**
 * AOP aspect that manages Hibernate Session transactions around mutating
 * DynamicCrudController endpoints (POST, PUT, DELETE).
 *
 * WHY this aspect exists instead of @Transactional:
 *   Dynamic entities are mapped via hbm.xml loaded into a native Hibernate
 *   SessionFactory. Spring's @Transactional binds to the JPA EntityManager,
 *   which has no knowledge of these dynamic entities.
 *   DynamicCrudServiceImpl already has its own executeInTransaction() helper
 *   that handles per-operation transactions correctly.
 *
 * SCOPE — controller layer only, not service layer:
 *   The aspect operates at the controller boundary so that a single HTTP
 *   request (e.g. a POST that creates a record AND writes audit data) is
 *   wrapped in one transaction.  Individual service-level transactions
 *   (executeInTransaction()) are still valid for direct service calls,
 *   but this aspect supersedes them when invoked via the controller.
 *
 *   EntitySchemaController is intentionally EXCLUDED:
 *     EntitySchemaServiceImpl.loadEntity() is already annotated @Transactional
 *     (Spring-managed, JPA datasource) and also runs Liquibase DDL and then
 *     rebuilds the SessionFactory after commit.  Wrapping it in a Hibernate
 *     Session transaction would introduce two independent transaction contexts,
 *     creating a nested-transaction conflict and breaking the afterCommit()
 *     reload hook.
 *
 * Transaction lifecycle:
 *   BEFORE  — open a Hibernate Session and begin a transaction; bind both to
 *             the current thread so service code can call openSession() and
 *             receive the same Session.
 *   SUCCESS — commit.
 *   FAILURE — rollback (without masking the original exception).
 *   ALWAYS  — close the Session and clear thread-locals.
 *
 * Thread-local session binding:
 *   The aspect stores the Session in {@link TransactionContext} so that
 *   DynamicCrudServiceImpl can obtain the same Session via
 *   {@code TransactionContext.getSession()}.  If no ambient session exists
 *   (direct service call, tests) the service falls back to opening its own
 *   session — no breaking change.
 */
@Aspect
@Component
public class DynamicCrudTransactionAspect {

    private final CustomLogger logger = new CustomLogger(DynamicCrudTransactionAspect.class);

    private final TenantSessionFactoryRegistry sessionFactoryRegistry;

    public DynamicCrudTransactionAspect(TenantSessionFactoryRegistry sessionFactoryRegistry) {
        this.sessionFactoryRegistry = sessionFactoryRegistry;
    }

    // ── Pointcuts ─────────────────────────────────────────────────────────────

    /** All public methods inside DynamicCrudController. */
    @Pointcut("within(com.karolium.controllers.DynamicCrudController)")
    private void inDynamicCrudController() {}

    /** Methods annotated with Spring's HTTP-mutating mapping annotations. */
    @Pointcut(
        "   @annotation(org.springframework.web.bind.annotation.PostMapping)"
            + "|| @annotation(org.springframework.web.bind.annotation.PutMapping)"
            + "|| @annotation(org.springframework.web.bind.annotation.DeleteMapping)"
    )
    private void mutatingHttpMethod() {}

    // ── Advice ────────────────────────────────────────────────────────────────

    /**
     * Wraps any POST / PUT / DELETE handler in DynamicCrudController with a
     * Hibernate transaction tied to the current tenant's SessionFactory.
     */
    @Around("inDynamicCrudController() && mutatingHttpMethod()")
    public Object aroundMutatingControllerMethod(ProceedingJoinPoint pjp) throws Throwable {

        String tenantId = TenantContext.getTenantId();
        String methodName = pjp.getSignature().getName();

        logger.info("Opening transaction — controller method: {}, tenant: {}", methodName, tenantId);

        SessionFactory sf = sessionFactoryRegistry.getSessionFactory(tenantId);
        Session session = sf.openSession();
        Transaction tx = null;

        try {
            // Bind to thread so service layer can participate in same session
            TransactionContext.bind(session);

            tx = session.beginTransaction();
            logger.debug("Transaction begun — method: {}, tenant: {}", methodName, tenantId);

            Object result = pjp.proceed();

            tx.commit();
            logger.info("Transaction committed — method: {}, tenant: {}", methodName, tenantId);

            return result;

        } catch (Exception ex) {
            safeRollback(tx, methodName, tenantId);
            throw ex;   // rethrow — GlobalExceptionHandler maps it to HTTP status

        } finally {
            TransactionContext.unbind();
            if (session.isOpen()) {
                session.close();
            }
            logger.debug("Session closed — method: {}, tenant: {}", methodName, tenantId);
        }
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private void safeRollback(Transaction tx, String methodName, String tenantId) {
        if (tx != null && tx.isActive()) {
            try {
                tx.rollback();
                logger.warn("Transaction rolled back — method: {}, tenant: {}", methodName, tenantId);
            } catch (Exception rollbackEx) {
                logger.error("Rollback failed — method: {}, tenant: {}, error: {}",
                    methodName, tenantId, rollbackEx.getMessage());
            }
        }
    }
}
package com.karolium.services.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.karolium.aspect.TransactionContext;
import com.karolium.clients.common.MetaDataService;
import com.karolium.config.tenant.context.TenantContext;
import com.karolium.config.tenant.persistence.TenantSessionFactoryRegistry;

import com.karolium.dto.DynamicPagedResponse;
import com.karolium.exceptions.DynamicEntityNotFoundException;
import com.karolium.services.DynamicCrudService;
import com.karolium.util.enums.MetadataType;
import com.karolium.util.MetadataDefinitionConverter;
import com.karolium.util.logging.CustomLogger;
import com.karolium.util.models.entity.AttributeMetadata;
import com.karolium.util.models.entity.JpaEntityMetadata;
import com.karolium.util.validators.DynamicEntityValidator;

import lombok.RequiredArgsConstructor;

/**
 * CRUD operations on runtime-defined (hbm.xml) dynamic entities.
 *
 * WHY native Hibernate Session instead of JPA EntityManager + @Transactional:
 *   Hibernate 6+ dropped hbm.xml support from the JPA/EMF bootstrap path.
 *   Dynamic entities are registered via Configuration.addInputStream() into a
 *   native SessionFactory — JPA's EntityManager has no awareness of them.
 *   Therefore Spring's @Transactional (which proxies EntityManager) cannot
 *   manage these operations.
 *
 * Transaction strategy:
 *   All mutating operations use executeInTransaction(), which guarantees
 *   explicit rollback on any failure — closing a Session does NOT implicitly
 *   roll back in all Hibernate/pool configurations, making try-with-resources
 *   alone insufficient.
 *
 */
@Service
@RequiredArgsConstructor
public class DynamicCrudServiceImpl implements DynamicCrudService {

    private final CustomLogger logger = new CustomLogger(DynamicCrudServiceImpl.class);

    private final TenantSessionFactoryRegistry sessionFactoryRegistry;
    private final DynamicEntityValidator validator;
    private final MetadataDefinitionConverter definitionConverter;
    private final MetaDataService metaDataService;

    // ── CREATE ─────────────────────────────────────────────────────────────────

    @Override
    public Map<String, Object> create(String entityName, Map<String, Object> data) {

        logger.info("Creating record for entity: {}", entityName);

        JpaEntityMetadata jpaEntityMetadata = fetchJpaEntityMetadata(entityName);
        validator.validate(data, jpaEntityMetadata);

        Map<String, Object> record = toAttributeNames(data, jpaEntityMetadata);
        record.put("createdByUserName",  currentUsername());
        record.put("modifiedByUserName", currentUsername());
        record.put("createdDateTime",    now());
        record.put("modifiedDateTime",   now());

        executeInTransaction(entityName, session -> session.persist(entityName, record));

        logger.info("Record created for entity: {}, id: {}", entityName, record.get("id"));
        return record;
    }

    // ── READ ALL ───────────────────────────────────────────────────────────────

    @Override
    @SuppressWarnings("unchecked")
    public DynamicPagedResponse getAll(String entityName, Pageable pageable) {

        logger.info("Fetching all records for entity: {}", entityName);

        fetchJpaEntityMetadata(entityName); // validates entity exists

        try (Session session = openSession()) {

            Long total = session
                .createQuery("SELECT COUNT(*) FROM " + entityName, Long.class)
                .uniqueResult();

            if (total == null) total = 0L;

            String orderClause = pageable.getSort().isSorted()
                ? pageable.getSort().stream()
                .map(o -> o.getProperty() + " " + o.getDirection().name())
                .collect(Collectors.joining(", "))
                : "id DESC";

            List<Map<String, Object>> content = session
                .createQuery("FROM " + entityName + " ORDER BY " + orderClause, Object.class)
                .setFirstResult((int) pageable.getOffset())
                .setMaxResults(pageable.getPageSize())
                .list()
                .stream()
                .map(o -> (Map<String, Object>) o)
                .toList();

            int totalPages = total == 0
                ? 0
                : (int) Math.ceil((double) total / pageable.getPageSize());

            logger.info("Fetched {}/{} for entity: {}", content.size(), total, entityName);

            return DynamicPagedResponse.builder()
                .content(content)
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .totalElements(total)
                .totalPages(totalPages)
                .last(pageable.getPageNumber() >= totalPages - 1)
                .build();
        }
    }

    // ── READ ONE ───────────────────────────────────────────────────────────────

    @Override
    @SuppressWarnings("unchecked")
    public Map<String, Object> findById(String entityName, Long id) {

        logger.info("Fetching record — entity: {}, id: {}", entityName, id);

        fetchJpaEntityMetadata(entityName);

        try (Session session = openSession()) {
            // session.find() replaces the deprecated session.get() in Hibernate 7
            Map<String, Object> record = (Map<String, Object>) session.find(entityName, id);
            if (record == null) throw new DynamicEntityNotFoundException(entityName, id);
            return record;
        }
    }

    // ── UPDATE ─────────────────────────────────────────────────────────────────

    @Override
    @SuppressWarnings("unchecked")
    public Map<String, Object> update(String entityName, Long id, Map<String, Object> data) {

        logger.info("Updating record — entity: {}, id: {}", entityName, id);

        JpaEntityMetadata metadata = fetchJpaEntityMetadata(entityName);
        validator.validate(data, metadata);

        Map<String, Object>[] resultHolder = new Map[1];

        executeInTransaction(entityName, session -> {

            Map<String, Object> existing = (Map<String, Object>) session.find(entityName, id);
            if (existing == null) throw new DynamicEntityNotFoundException(entityName, id);

            // Merge — never overwrite id or creation audit fields
            toAttributeNames(data, metadata).forEach((k, v) -> {
                if (!k.equals("id")
                    && !k.equals("createdByUserName")
                    && !k.equals("createdDateTime")) {
                    existing.put(k, v);
                }
            });

            existing.put("modifiedByUserName", currentUsername());
            existing.put("modifiedDateTime",   now());

            session.merge(entityName, existing);
            resultHolder[0] = existing;
        });

        logger.info("Record updated — entity: {}, id: {}", entityName, id);
        return resultHolder[0];
    }

    // ── DELETE ─────────────────────────────────────────────────────────────────

    @Override
    @SuppressWarnings("unchecked")
    public void delete(String entityName, Long id) {

        logger.info("Deleting record — entity: {}, id: {}", entityName, id);

        fetchJpaEntityMetadata(entityName);

        executeInTransaction(entityName, session -> {
            Map<String, Object> record = (Map<String, Object>) session.find(entityName, id);
            if (record == null) throw new DynamicEntityNotFoundException(entityName, id);
            session.remove(record);
        });

        logger.info("Record deleted — entity: {}, id: {}", entityName, id);
    }

    // ── Transaction infrastructure ─────────────────────────────────────────────

    /**
     * Executes a Hibernate Session operation within a guarded transaction.
     *
     * Two modes:
     *
     * 1. AMBIENT (controller request via DynamicCrudTransactionAspect):
     *    TransactionContext holds an open Session with an active transaction
     *    started by the aspect.  This method simply participates — it does NOT
     *    begin/commit/rollback.  The aspect owns the transaction boundary and
     *    will commit or rollback when the controller method exits.
     *    The session is NOT closed here (it belongs to the aspect).
     *
     * 2. STANDALONE (direct service call, tests, background jobs):
     *    No ambient session exists.  A fresh Session is opened, a transaction
     *    is started, committed on success, rolled back on failure, and the
     *    session is closed in the finally block — identical to the original
     *    behaviour.
     *
     * Why not @Transactional:
     *  Spring's @Transactional binds to the JPA EntityManager. Dynamic entities
     *  exist only in the native SessionFactory (hbm.xml via addInputStream) —
     *  the EntityManager has no knowledge of them.
     */
    private void executeInTransaction(String entityName, SessionWork work) {

        // ── Mode 1: aspect-managed ambient session ─────────────────────────────
        if (TransactionContext.isActive()) {
            Session ambient = TransactionContext.getSession();
            try {
                work.execute(ambient);
                // commit/rollback owned by the aspect — nothing to do here
            } catch (Exception e) {
                // Mark the transaction for rollback so the aspect's commit fails
                // cleanly rather than silently persisting partial state
                Transaction tx = ambient.getTransaction();
                if (tx != null && tx.isActive()) {
                    tx.markRollbackOnly();
                }
                throw e;
            }
            return;
        }

        // ── Mode 2: standalone — own the full transaction lifecycle ────────────
        try (Session session = openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                work.execute(session);
                tx.commit();
            } catch (Exception e) {
                safeRollback(tx, entityName);
                throw e; // rethrow — let GlobalExceptionHandler map it
            }
        }
    }

    /**
     * Rolls back without masking the original exception.
     * Any rollback failure is logged but not re-thrown.
     */
    private void safeRollback(Transaction tx, String entityName) {
        try {
            if (tx != null && tx.isActive()) {
                tx.rollback();
                logger.warn("Transaction rolled back for entity: {}", entityName);
            }
        } catch (Exception rollbackEx) {
            logger.error("Rollback failed for entity: {} — {}", entityName, rollbackEx.getMessage());
        }
    }

    @FunctionalInterface
    private interface SessionWork {
        void execute(Session session);
    }

    // ── Private helpers ────────────────────────────────────────────────────────

    private JpaEntityMetadata fetchJpaEntityMetadata(String entityName) {

        return definitionConverter.fromDefinitionMap(metaDataService.getByNameAndType(entityName,
            MetadataType.ENTITY), JpaEntityMetadata.class);

    }

    /**
     * Returns the ambient Session bound by DynamicCrudTransactionAspect
     * when a controller-level transaction is active, so all service operations
     * within a single HTTP request share one session and one transaction.
     *
     * Falls back to opening a fresh session when called directly (e.g. from
     * tests or other non-controller callers) — no breaking change.
     */
    private Session openSession() {
        Session ambient = TransactionContext.getSession();
        if (ambient != null && ambient.isOpen()) {
            return ambient;
        }
        SessionFactory sf = sessionFactoryRegistry
            .getSessionFactory(TenantContext.getTenantId());
        return sf.openSession();
    }

    /**
     * Maps incoming data keys to Hibernate attribute names (camelCase),
     * coercing values to the declared data types.
     * Accepts both camelCase attribute names and snake_case column names from callers.
     */
    private Map<String, Object> toAttributeNames(Map<String, Object> data,
        JpaEntityMetadata metadata) {

        Map<String, Object> result = new HashMap<>();
        data.forEach((key, value) ->
            metadata.getAttributes().stream()
                .filter(a -> a.getName().equals(key) || a.getColumnName().equals(key))
                .findFirst()
                .ifPresentOrElse(
                    a -> result.put(a.getName(), coerce(value, a)),
                    () -> result.put(key, value)   // pass-through unknown keys for Hibernate to reject
                )
        );
        return result;
    }

    private Object coerce(Object value, AttributeMetadata attr) {

        if (value == null) return null;

        return switch (attr.getDataType().toUpperCase()) {

            case "NUMERIC", "DECIMAL", "BIGDECIMAL" -> {
                if (value instanceof BigDecimal bd) yield bd;
                yield new BigDecimal(value.toString());
            }
            case "LONG", "BIGINT" -> {
                if (value instanceof Long l) yield l;
                yield ((Number) value).longValue();
            }
            case "INTEGER", "INT" -> {
                if (value instanceof Integer i) yield i;
                yield ((Number) value).intValue();
            }
            case "DOUBLE", "FLOAT" -> {
                if (value instanceof Double d) yield d;
                yield ((Number) value).doubleValue();
            }
            case "TIMESTAMP", "INSTANT", "LOCALDATETIME" -> {
                if (value instanceof java.util.Date d) yield d;
                if (value instanceof java.time.Instant i) yield java.util.Date.from(i);
                yield java.util.Date.from(java.time.Instant.parse(value.toString()));
            }
            case "DATE" -> {
                if (value instanceof java.sql.Date sd) yield sd;
                if (value instanceof java.time.LocalDate ld) yield java.sql.Date.valueOf(ld);
                yield java.sql.Date.valueOf(java.time.LocalDate.parse(value.toString()));
            }
            case "TIME" -> {
                if (value instanceof java.sql.Time t) yield t;
                if (value instanceof java.time.LocalTime lt) yield java.sql.Time.valueOf(lt);
                yield java.sql.Time.valueOf(java.time.LocalTime.parse(value.toString()));
            }
            case "BOOLEAN", "BOOL" -> {
                if (value instanceof Boolean b) yield b;
                yield Boolean.parseBoolean(value.toString());
            }
            case "UUID" -> {
                if (value instanceof java.util.UUID u) yield u;
                yield java.util.UUID.fromString(value.toString());
            }
            default -> value;
        };
    }

    private static java.util.Date now() {
        return java.util.Date.from(java.time.Instant.now());
    }

    private static String currentUsername() {
        return TenantContext.getUsername();
    }
}
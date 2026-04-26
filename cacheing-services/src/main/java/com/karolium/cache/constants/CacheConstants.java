package com.karolium.cache.constants;

import java.time.Duration;
import java.util.Map;

/**
 * Class for Base Constants
 *
 */
public final class CacheConstants {

    private CacheConstants() {
    }

    public record CachePolicy(
        Duration ttl,
        boolean enabled,
        boolean encrypted
    ) {
    }

    // Map of Services with Cache Policy
    public static final Map<String, CachePolicy> CACHE_POLICY_MAP =
        Map.ofEntries(
            Map.entry(BaseConstants.HIERARCHY,
                new CachePolicy(Duration.ofDays(90), true, true)),

            Map.entry(BaseConstants.ENTITY,
                new CachePolicy(Duration.ofDays(30), true, true)),

            Map.entry(BaseConstants.COMPANY,
                new CachePolicy(Duration.ofDays(365), true, true)),

            Map.entry(BaseConstants.CACHED_COMPANY_METADATA,
                new CachePolicy(Duration.ofDays(365), true, true)),

            Map.entry(BaseConstants.USER_GROUP,
                new CachePolicy(Duration.ofDays(7), true, true)),

            Map.entry(BaseConstants.USER_MODULE,
                new CachePolicy(Duration.ofDays(30), true, true)),

            Map.entry(BaseConstants.CR_USER_SERVICE,
                new CachePolicy(Duration.ofDays(30), true, true)),

            Map.entry(BaseConstants.USERS,
                new CachePolicy(Duration.ofDays(7), true, true)),

            Map.entry(BaseConstants.USER_ROLES,
                new CachePolicy(Duration.ofDays(30), true, true)),

            Map.entry(BaseConstants.SCHEMA_VIEW,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.SCHEMA_CONFIG,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.CR_SCHEMA_CONFIG,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.CROSS_SCHEMA_LINKAGE_COLLECTION,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.UPLOAD_FORM_BUILDER,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.RULE,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.RULE_SET,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.MAPPING,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.TRANSLATOR,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.TRANSFORM_AND_TRANSLATE,
                new CachePolicy(Duration.ofDays(180), false, false)),

            Map.entry(BaseConstants.DYNAMIC_QUERY,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.EVALUATE_AND_UPDATE,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.PARAM_SET_CONFIG,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.EVALUATE_AND_FILTER,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.RESTRICTION,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.WORK_FLOW,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.ENDPOINT,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.API_DEFINITION,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.SOAP_DEFINITION,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.EXTERNAL_SYSTEM,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.DATALOADER,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.FORM_CONFIG,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.BARCODE_TEMPLATE,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.COMPUTE,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.EXTERNAL_API_AUTHENTICATION,
                new CachePolicy(Duration.ofDays(7), true, true)),

            Map.entry(BaseConstants.SSL_CERTIFICATE,
                new CachePolicy(Duration.ofDays(30), true, true)),

            Map.entry(BaseConstants.REPORT_PROFILE,
                new CachePolicy(Duration.ofDays(7), true, true)),

            Map.entry(BaseConstants.PRINTER_PROFILE,
                new CachePolicy(Duration.ofDays(30), true, true)),

            Map.entry(BaseConstants.PRINTER_REPORT_GROUP,
                new CachePolicy(Duration.ofDays(90), true, true)),

            Map.entry(BaseConstants.EMAIL_TEMPLATE,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.MASTER_PLANNER_SERVICE,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.APPROVAL_SERVICE,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.COMPOSING_RECASTER,
                new CachePolicy(Duration.ofDays(180), true, true)),

            Map.entry(BaseConstants.SWAGGER_SERVICE,
                new CachePolicy(Duration.ofDays(180), false, false))
        );

    public static final String RESULT_KEY = "Runtime_Result";

    public static final String KEY_VALUE_SEPARATOR = BaseConstants.EQUALS_OPERATOR;
    public static final String FIELD_SEPARATOR = "|";
    public static final int MAX_KEY_LENGTH = 128;
    public static final String NULL_STRING = "NULL";
    public static final String SYSTEM = "System";
    public static final long MAX_API_RESPONSE_CACHEABLE_SIZE = 1024L * 1024L; // 1MB

}

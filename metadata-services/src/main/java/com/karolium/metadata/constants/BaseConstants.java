package com.karolium.metadata.constants;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * Class for Base Constants
 *
 * @author Prasanna, Vikram, Shivling
 */
public final class BaseConstants {

    /**
     * Company Constants
     */
    public static final String COMPANY = "company";
    public static final String COMPANY_CODE_PLATFORM = "ucbos";
    public static final String COMPANY_CODE_PLATFORM_UPPER = "Ucbos";
    public static final String COMPANY_PREFIX = "/ucbos/company/";
    public static final String COMPANY_METADATA_PREFIX = "/ucbos/companymetadata/";
    public static final String COMPANY_CODE = "companyCode";
    public static final String PATH_RANGE_INDEX_URI = "/ucbos/pathrangeindexes/path-range-indexes";
    public static final String EXTENSION_PATH_RANGE_INDEX_URI = "/ucbos/pathrangeindexes/extension-path-range-indexes";
    public static final String COMPANY_USER_EMAIL = "/user/emailAddress";
    public static final String LOG = "log";
    public static final String LOG_PROPERTY = "${exchangeProperty[log]}";
    public static final String COMPANY_USER_POOL_METADATA = "companyUserPoolMetadata";
    public static final String LOGIN_SCREEN_LOGO = "loginScreenLogo";
    public static final String COMPANY_TAGLINE = "companyTagline";
    public static final String COMPANY_CODE_DOESNT_EXIST =
        "Entered company code is incorrect, please enter the correct one!";
    public static final String USER_DETAILS = "userDetails";
    public static final String GRANTED_AUTHORITY_LIST = "grantedAuthorityList";
    public static final String IS_ADMIN_USER = "isAdminUser";
    public static final String UNREAD_NOTIFICATIONS = "unreadNotifications";
    public static final String ENVIRONMENT_NAME = "environmentName";
    public static final String BUILD_VERSION = "buildVersion";
    public static final String COMPUTE_CONFIG = "computeconfig";
    public static final String INITIAL_SEARCH_MODULE_AND_SERVICES = "initialSearchModulesAndServices";
    public static final String ALL_MODULES_AND_SERVICES = "allModulesAndServices";
    public static final String ASSET = "asset";

    /**
     * Session Constants
     */
    public static final String SESSION_OBJ_USER_COMPANY = "userCompany";

    /**
     * User Constants
     */
    public static final String USER_MODULE_NAME = "Privileges";
    public static final String USER_SERVICE_NAME = "User";
    public static final String USER_ACTION_ADD = "add";
    public static final String USER_ACTION_REMOVE = "delete";
    public static final String ADD_USER_DETAIL_MESSAGE = "Added User";
    public static final String REMOVE_USER_DETAIL_MESSAGE = "Removed User";
    public static final String LOGIN_USER_DETAIL_MESSAGE = "Update or modify User";
    public static final String PREFIX_OF_OKTA_USER_NAME = "Okta_";
    public static final String USERNAME_PATTERN = "(^[a-zA-Z]+[0-9]*([_]?[a-zA-Z0-9]+)*$)|(^System Created$)";
    public static final String OBJECT_ID = null;
    public static final String[] ASSET_TYPE = {BaseConstants.ASSET_TYPE_MODULE, BaseConstants.ASSET_TYPE_SCHEMA,
        BaseConstants.ASSET_TYPE_SERVICE, BaseConstants.ASSET_TYPE_WIDGET, BaseConstants.ASSET_TYPE_REPORT};

    /**
     * UserGroup Constants
     */
    public static final String USER_GROUP = "userGroup";
    public static final String USER_ROLES = "roles";
    public static final String USER_GROUPS = "usersgroup";
    public static final String USERS = "users";
    public static final String DASH_BOARD_PROPAGATION_NOTIFICATION_SUCCESS_DETAIL_MESSAGE =
        " - Please check latest Dashboard changes rolled out now.";
    public static final String DASH_BOARD_PROPAGATION_NOTIFICATION_FAILURE_DETAIL_MESSAGE =
        " - Dashboard Propagation Failed.";
    public static final String DASH_BOARD_PROPAGATION_NOTIFICATION_SUCCESS_MESSAGE =
        " - Successfully Completed Dashboard Propagation.";
    public static final String NOTIFICATION_ATTENTION_TITLE = "Attention!";
    public static final String NOTIFICATION_DASHBOARD_PROPAGATION_TYPE = "propagation";
    public static final String NOTIFICATION_BULK_UPDATE_TYPE = "bulkUpdate";
    public static final String HIERARCHY_UPDATE_NOTIFICATION_DETAIL_MESSAGE =
        "Your profile has been updated with the latest hierarchy changes."
            + " You'll be logged out in 10 seconds for the updates to take effect.";
    public static final String NOTIFICATION_TYPE_LOGOUT = "logout";
    public static final String USER_GROUP_PERMISSION_CHANGED_NOTIFICATION_DETAIL_MESSAGE =
        "Your user group permissions have changed. You will be automatically logged out in 5 seconds for the"
            + " changes to take effect. Please sign back in to continue..";
    public static final String USER_NAMES = "userNames";
    public static final String USER_GROUP_DELETION_NOTIFICATION_DETAIL_MESSAGE = "You no longer have access to "
        + "the current user group. You will be logged out in 3 seconds. Please log in again.";

    public static final String SCHEMA_BULK_UPDATE_MESSAGE = " completed bulk update for ";
    public static final String SCHEMA_BULK_UPDATE_MESSAGE_FAILED = "Failed bulk update for ";
    /**
     * Entity Constants
     */
    public static final String ENTITY_PREFIX = "/ucbos/entity/";
    public static final String ENTITY_NAME = "entityName";
    public static final String ATTRIBUTE_NAME = "attributeName";
    public static final String ENTITY_RESPONSE = "entityResponse";
    public static final String BOOLEAN_DATATYPE = "boolean";
    public static final String INTEGER_DATATYPE = "integer";
    public static final String LONG_DATATYPE = "long";
    public static final String DATE_DATATYPE = "date";
    public static final String DATETIME_DATATYPE = "dateTime";
    public static final String DOUBLE_DATATYPE = "decimal";
    public static final String STRING_DATATYPE = "string";
    public static final String TIME_DATATYPE = "time";
    public static final String PERCENTAGE_DATATYPE = "percentage";
    public static final String DECIMAL_DATATYPE = "numericWithDecimals";
    public static final String LIST_DATATYPE = "list";
    public static final String TWO_VALUE_LIST_DATATYPE = "twoValueList";

    /**
     * EntityInstance Constants
     */
    public static final String ENTITY_INSTANCE_PREFIX = "/ucbos/entityinstance/";
    public static final String ENTITY_INSTANCE = "entityinstance";
    public static final String INSTANCE_NAME = "InstanceName";
    public static final String ENTITY_INSTANCE_STATUS = "Active";
    public static final String ENTITY_INSTANCE_TWO_VALUES_SEPARATOR = "|";
    public static final String ENTITY_INSTANCE_NAME = "/entityinstance/instanceName";
    public static final String ENTITY_INSTANCE_ENTITY_NAME = "/entityinstance/entityName";
    public static final String FAILED_TO_VALIDATE_ENTITY_INSTANCE_ATTRIBUTE =
        "Failed to Validate Entity Instance Attribute {}";
    public static final String FAILED_TO_VALIDATE_ENTITY_INSTANCE_ATTRIBUTE_EXCEPTION =
        "Failed to Validate Entity Instance Attribute {}, Exception";
    public static final String RETRIEVED_RECORDS = "Retrieved {} Records";

    /**
     * Hierarchy Constants
     */
    public static final String HIERARCHY = "hierarchy";
    public static final String HIERARCHY_NAME = "hierarchyName";
    public static final String HIERARCHY_PREFIX = "/ucbos/hierarchy/";
    public static final String HIERARCHY_TREE = "hierarchyTree";

    public static final String HIERARCHY_TREE_PREFIX = "/ucbos/hierarchy/hierarchytree/";
    public static final String HIERARCHY_GRAPH_PREFIX = "/hierarchygraph/";
    public static final String CROSS_LINKED_SCHEMAS = "CrossLinkedSchemas";

    public static final String HIERARCHY_TYPE_ENTITY = "Entity";

    /**
     * External System Constants
     */
    public static final String EXTERNAL_SYSTEM_PREFIX = "/ucbos/externalsystem/";
    public static final String EXTERNAL_SYSTEM_FILTER_SYSTEM_NAME = "externalSystemName";
    public static final String EXTERNAL_SYSTEM_FILTER_SYSTEM_NAME_WITH_VERSION = "systemNameWithVersion";
    public static final String EXTERNAL_SYSTEM_FILTER_VENDOR_NAME = "vendorName";
    public static final String EXTERNAL_SYSTEM_FILTER_NICK_NAME = "nickName";

    /**
     * Widget Constants
     */
    public static final String WIDGET_PREFIX = "/ucbos/widget/";
    public static final String WIDGET = "widget";
    public static final String MAP_WIDGET_BY_FILTER = "mapWidgetByFilter";
    public static final String WIDGET_UNIQUE_ID = "uniqueId";
    public static final String REST_WIDGET = "restwidget";
    public static final String QUERY_WIDGET = "querywidget";
    public static final String EXPRESSION_QUERY_WIDGET = "expression";
    public static final String DYNAMIC_QUERY_WIDGET = "dynamicquery";
    public static final String ML_MODEL_WIDGET = "mlmodelwidget";
    public static final String WORLD_MAP_WIDGET = "worldmapwidget";
    public static final String SMART_PLANNING_WIDGET = "smartplanningwidget";
    public static final String AUDIT_WIDGET = "auditwidget";
    public static final String THREE_D_WIDGET = "3Dwidget";
    public static final String SERVICE_WIDGET_TYPE = "servicewidget";
    public static final String MULTI_WIDGET = "multiwidget";
    public static final String WIDGET_IS_OF_TYPE = "Widget is of Type {}";
    public static final String WIDGET_TYPE_XPATH = "/widget/widgetType";
    public static final String WIDGET_NAME_XPATH = "/widget/widgetName";
    public static final String USER_WIDGET_FLOW_TYPE = "user";
    public static final String USER_GROUP_WIDGET_FLOW_TYPE = "userGroup";
    public static final String STRATEGY_SCHEMA_NAME = "strategySchemaName";
    public static final String IS_PROPAGATED = "isPropagated";
    public static final String SECONDARY_SERVICE_CONFIG_NAME = "serviceConfigName";
    public static final String WIDGET_TYPE = "widgetType";

    /**
     * Data Preparation Constants
     */
    public static final String DATA_PREPARATION_NAME_XPATH = "/DataPreparationConfig/dataPreparationName";
    public static final String DATA_PREPARATION_STATUS_XPATH = "/DataPreparationConfig/status";
    public static final String DATA_PREPARATION_WORKSPACE_XPATH = "/DataPreparationConfig/workspaceName";
    public static final String FILE_UPLOADED = "File Uploaded";
    public static final String MIME_TYPE_CSV = "data:text/csv;base64,";
    public static final String MIME_TYPE_PDF = "data:application/pdf;base64,";

    /**
     * Data Treatment And Analysis Constants
     */
    public static final String DATA_TREATMENT_ANALYSIS_NAME_XPATH =
        "/DataTreatmentAndAnalysisConfig/dataTreatmentAndAnalysisName";
    public static final String DATA_TREATMENT_ANALYSIS_STATUS_XPATH = "/DataTreatmentAndAnalysisConfig/status";
    public static final String DATA_TREATMENT_ANALYSIS_WORKSPACE_XPATH =
        "/DataTreatmentAndAnalysisConfig/workspaceName";

    /**
     * ML Modelling Constants
     */
    public static final String DATA_MODELLING_NAME_XPATH = "/MLModelConfig/modelName";
    public static final String DATA_MODELLING_STATUS_XPATH = "/MLModelConfig/status";
    public static final String Data_MODELLING_WORKSPACE_XPATH = "/MLModelConfig/workspaceName";
    public static final String DATA_MODELLING_MODEL_TYPE_XPATH = "/MLModelConfig/modelType";
    public static final String DATA_MODELLING_IS_OCR_XPATH = "/MLModelConfig/isOCR";
    public static final String ML_MODEL_WORKSPACE_WIDGET_TYPE = "mlworkspacewidget";
    public static final String ML_MODEL_WORKSPACE_WIDGET_TYPE_DATA_PREPARATION = "datapreparation";
    public static final String ML_MODEL_WORKSPACE_WIDGET_TYPE_DATA_TREATMENT = "datatreatmentandanalysis";
    public static final String ML_MODEL_WORKSPACE_WIDGET_TYPE_ML_MODEL = "mlmodel";
    public static final String ML_MODEL_RunId = "runId";
    public static final String PARAMETER_FILE_KEY = "fileKey";

    /**
     * Schema Constants
     */
    public static final String SCHEMA_NAME_ELEMENT = "Schema Name";
    public static final String SCHEMA_CONFIG = "schemaconfig";
    public static final String MASTER_SCHEMA_UNIQUE_IDENTIFIER_TYPE = "uniqueIdentifiers";
    public static final String MASTER_SCHEMA_SCHEMA_IDENTIFIER_TYPE = "schemaIdentifier";
    public static final String SCHEMA_ACTIVE_STATUS = "active";
    public static final String SCHEMA_INACTIVE_STATUS = "inactive";
    public static final String SCHEMA_TYPE_NON_MASTER_SCHEMA = "nonmasterschema";
    public static final String SCHEMA_TYPE_MASTER_SCHEMA = "masterschema";
    public static final String MODULE_CONFIGURATION_NAME = "BaseConfig";
    public static final String SERVICE_CONFIGURATION_NAME = "Endpoint";
    public static final String SCHEMA_UI_JSON = "schemaUiJson";
    public static final String SCHEMA_XSD_JSON = "schemaXsdJson";
    public static final String SCHEMA_IDENTIFIER_XPATH = "/schema/schemaIdentifier";
    public static final String SCHEMA_NAME_XPATH = "/schema/schemaName";
    public static final String REF_XML_FILE_NAME = "refxml.xsd";
    public static final String SCHEMA_STATUS_XPATH = "/schema/status";
    public static final String SCHEMA_TYPE_XPATH = "/schema/schemaType";
    public static final String SCHEMA_IS_STRATEGY_XPATH = "/schema/isStrategy";
    public static final String SCHEMA_NAME = "schemaName";
    public static final String XSD = "xsd";
    public static final String SCHEMA_ELEMENT = "schemaElement";
    public static final String SOURCE_TYPE_SCHEMA_ELEMENT = "Schema Element";
    public static final String TRUNCATE_DATE = "truncateDate";
    public static final String TRUNCATE_TIME = "truncateTime";
    public static final String CREATE_FROM = "createFrom";
    public static final String SCHEMA_FILE_NAME = "schemaFileName";
    public static final String SWAGGER_API_NAME = "/swaggerspec/apiName";
    public static final String SWAGGER_TENANT_ID = "/swaggerspec/tenantId";
    public static final String SWAGGER_IS_CURRENT = "/swaggerspec/isCurrent";
    public static final String SWAGGER_SPEC_VERSION = "/swaggerspec/specVersion";
    /**
     * SchemaView Constants
     */
    public static final String SCHEMA_VIEW_LIST = "schemaViewList";
    public static final String SCHEMA_VIEW = "schemaview";
    public static final String UCBOS_SCHEMA_VIEW_XPATH = "/ucbos/schemaView/";
    public static final String SCHEMA_VIEW_SCHEMA_NAME_XPATH = "/schemaView/schemaName";
    public static final String SCHEMA_VIEW_NAME_XPATH = "/schemaView/schemaViewName";
    public static final String UPDATE_SCHEMA_VIEW_SUCCESS_MESSAGE = "Successfully updated schema views";
    public static final String UPDATE_SCHEMA_VIEW_FAILURE_MESSAGE = "Failed to updated schema views";
    public static final String SCHEMA_VIEW_NAME = "schemaViewName";

    /**
     * EndPoint and EndPoint Schema Constants
     */
    public static final String ENDPOINT = "endpoint";
    public static final String ENDPOINT_SERVICE_NAME = "Endpoint";
    public static final String ENDPOINT_STATUS_PATCH_FRAGMENT = "status";
    public static final String ENDPOINT_NAME = "endPointName";
    public static final String PROC_INSTANCE_ID = "procInstanceId";
    public static final String ENDPOINT_PREFIX = "/ucbos/endpoint/";
    public static final String UCBOS_PREFIX = "/ucbos/";
    public static final String ENDPOINT_ENDPOINT_NAME_XPATH = "/endpoint/endPointName";
    public static final String ENDPOINT_ENDPOINT_STATUS_XPATH = "/endpoint/status";
    public static final String ENDPOINT_ENDPOINT_TYPE_XPATH = "/endpoint/endPointType";
    public static final String ENDPOINT_WORKFLOW_NAMES_XPATH = "/endpoint/workflowNames";
    public static final String ENDPOINT_TYPE_INBOUND = "inbound";
    public static final String ENDPOINT_TYPE = "endpointType";
    public static final String COMMUNICATION_TYPE = "communicationType";
    public static final String ENDPOINT_IS_DATA_UPLOAD_XPATH = "/endpoint/dataUpload";
    public static final String ENDPOINT_ACTIVE_STATUS = "active";
    public static final String DESTINATION_DETAILS = "destinationDetails";
    public static final String ENDPOINT_EXTERNAL_SYSTEM_NAME_AND_VERSION_XPATH =
        "/endpoint/externalSystemNameAndVersion";
    public static final String PARTIAL_SUCCESS = "partialSuccess";
    public static final String FULL_SUCCESS = "fullSuccess";

    public static final String DATALOADER_PREFIX = "/ucbos/dataloader/";

    /**
     * Appdata for splitType details
     */
    public static final String SPLIT_BY_TYPE = "splitType";
    public static final String SPLIT_BY_PATH = "splitbypath";
    public static final String SPLIT_BY_RECORD = "splitbyrecord";
    public static final String SPLIT_COMPLETE = "splitComplete";
    public static final String SPLIT_COUNT = "splitCount";

    /**
     * Schema Mapping Constants
     */
    public static final String SCHEMA_MAPPING_LIST = "schemaMappingList";
    public static final String UPDATE_SCHEMA_MAPPING_SUCCESS_MESSAGE = "Successfully updated schema mappings";
    public static final String UPDATE_SCHEMA_MAPPING_FAILURE_MESSAGE = "Failed to update schema mappings";
    public static final String SCHEMA_MAPPING_DOCUMENT_PREFIX = "/ucbos/mapping/";
    public static final String SCHEMA_MAPPING_OPERATION_XPATH = "/element/operation";
    public static final String SCHEMA_MAPPING_PROPERTY_XPATH = "/element/property";
    public static final String SCHEMA_MAPPING_PROPERTY_DELETE_TYPE = "property";
    public static final String SCHEMA_MAPPING_OPERATION_DELETE_TYPE = "operation";
    public static final String SCHEMA_MAPPING_PROPERTY_OPERATION_DELETE = "fullDelete";
    public static final String SCHEMA_MAPPING_OPERATION_ELEMENT_TYPE_XPATH = "/element/operation/elementType";
    public static final String SCHEMA_MAPPING_PROPERTY_ELEMENT_TYPE_XPATH = "/element/property/propertyType";
    public static final String SCHEMA_MAPPING_OPERATION_MAPPING_XPATH = "/element/mapping";
    public static final String SCHEMA_MAPPING_MULTI_MAP_PREFIX = "/ucbos/multimap/";
    public static final String SCHEMA_MAPPING_NAME_XPATH = "/mapping/name";
    public static final String SCHEMA_MAPPING_SOURCE_SCHEMA_NAME_XPATH = "/mapping/sourceName";
    public static final String SCHEMA_MAPPING_TARGET_SCHEMA_NAME_XPATH = "/mapping/targetName";
    public static final String SCHEMA_MAPPING_IS_PRIMARY_MAPPING_XPATH = "/schemamapping/primaryMapping";
    public static final String DATE_TIME = "datetime";
    public static final String DATE_TIME_TO_DATE = "datetime_date";
    public static final String DATE_TIME_TO_TIME = "datetime_time";
    public static final String DATE_TO_DATETIME = "date_datetime";

    /**
     * Inventory Constants
     */
    public static final String INTEGRATION_COLLECTION = "integration";
    public static final String[] INVENTORY_COLLECTIONS = {"inventory", INTEGRATION_COLLECTION};
    public static final String TWO_VALUES_DELIMITER = "\\|";
    public static final String INVENTORY_HASH_ONLY = "#";
    public static final String INVENTORY_WILDCARD = "*";
    public static final String FAILED_TO_DELETE_DOCUMENT_AS_CONCURRENT_DELETIONS_FOUND_FOR_THE_DOCUMENT =
        "Failed to delete document as concurrent deletions found for the document {}";
    public static final String FAILED_TO_UPDATE_DOCUMENT_AS_CONCURRENT_UPDATES_FOUND_FOR_THE_DOCUMENT =
        "Failed to update document as concurrent updates found for the document {}";
    public static final String MORE_THAN_ONE_VALUE_RETRIEVED_FOR_XPATH = "More than one value retrieved for XPath {} ";
    public static final String RETRY_TO_INSERT_DOCUMENT_WITH_URI = "Retry {} to insert document with URI {}";

    public static final String MAPPING_PREFIX = "/ucbos/mapping/";

    /**
     * Rule Constants
     */
    public static final String RULE_NAME = "ruleName";
    public static final String RULE_NAME_XPATH = "//ruleName";

    public static final String RULE_NAME_XPATH_FULL = "/rule/ruleName";
    public static final String RULE_NAME_STRATEGY_SCHEMA_NAME = "/rule/strategySchemaName";
    public static final String REF_ELEMENT_XML_SUFFIX = "/refXML";
    public static final String RULE_PREFIX = "/ucbos/rule/";
    public static final String RULE_FAIL_ACTION_WARNING = "warning";
    public static final String RULE_FAIL_ACTION_ERROR = "error";
    public static final String RULE_FAIL_ACTION = " ruleFailAction";
    public static final String RULE_EXIT_ACTION = "exitType";
    public static final String RULE_FROM_OBJ_XPATH = ".//ruleconditions/rulecondition/fromObj";
    public static final String RULE_CONDITION_STARTS_WITH_FORM = ".//ruleconditions/rulecondition[fn:starts-with(ruleConditionType, \"form-\")]";

    public static final String RULE_CONSTANT = "Rule: ";

    public static final String RULE_SET_CONSTANT = "RuleSet: ";

    public static final String RULE_ACTION_CONSTANT = "Rule Action: ";

    public static final String RULE_SET_ACTION_CONSTANT = "RuleSet Action: ";

    public static final String RULE_EXIT_TYPE = "Exit";

    public static final String RULE_CONTINUE_TYPE = "Continue";
    public static final String RULE_DEPENDS_ON_ENABLED = "Depends on enabled in rule";
    public static final String BOOLEAN_YES_CONSTANT = "yes";
    public static final String BOOLEAN_NO_CONSTANT = "no";
    public static final String BOOLEAN_Y_CONSTANT = "y";
    public static final String BOOLEAN_N_CONSTANT = "n";
    public static final String BOOLEAN_ZERO_CONSTANT = "0";
    public static final String BOOLEAN_ONE_CONSTANT = "1";
    public static final String CTS_TRUE_QUERY_CONSTANT = "cts:true-query()";
    public static final String CTS_FALSE_QUERY_CONSTANT = "cts:false-query()";
    public static final String RULE_EQUALS_TO_CONSTANT = "equalsTo";
    public static final String RULE_NOT_EQUALS_TO_CONSTANT = "notEqualTo";
    public static final String RULE_STARTS_WITH_CONSTANT = "startsWith";
    public static final String RULE_ENDS_WITH_CONSTANT = "endsWith";
    public static final String RULE_GREATER_THAN = "greaterThan";
    public static final String RULE_LESSER_THAN = "lessThan";
    public static final String RULE_GREATER_THAN_OR_EQUALS = "greaterThanOrEqualTo";
    public static final String RULE_LESSER_THAN_OR_EQUALS = "lessThanOrEqualTo";
    public static final String RULE_CONTAINS = "contains";
    public static final String RULE_IN = "in";
    public static final String RULE_IS_NULL = "isNull";
    public static final String RULE_IS_NOT_NULL = "isNotNull";
    public static final String RULE_EXISTS = "exists";
    public static final String RULE_NOT_EXISTS = "notExists";
    public static final String RULE_SCHEMA_DEFAULT_CONDITION = "schema-default";
    public static final String RULE_SCHEMA_SCHEMA_CONDITION = "schema-schema";
    public static final String RULE_SCHEMA_ENTITY_CONDITION = "schema-entity";
    public static final String RULE_SCHEMA_API_CONDITION = "schema-api";
    public static final String RULE_TYPE_OCR_TO_DEFAULT = "ocr-default";
    public static final String RULE_TYPE_OCR_TO_SCHEMA = "ocr-schema";
    public static final String RULE_TYPE_OCR = "ocrRule";
    public static final String RULE_DURATION_DESIGNATOR = "P";
    public static final String RULE_DAY_TIME_DURATION_DAYS = "D";
    public static final String RULE_DAY_TIME_DURATION_DATE_AND_TIME_SEPARATOR = "T";
    public static final String RULE_DAY_TIME_DURATION_HOURS = "H";
    public static final String RULE_DAY_TIME_DURATION_MINUTES = "M";
    public static final String RULE_DAY_TIME_DURATION_SECONDS = "S";
    public static final String RULE_YEAR_MONTH_DURATION_YEARS = "Y";
    public static final String RULE_YEAR_MONTH_DURATION_MONTHS = "M";
    public static final String RULE_QUERY_AND = "and";
    public static final String RULE_QUERY_OR = "or";
    public static final String RULE_JAVA_AND = "&&";
    public static final String RULE_JAVA_OR = "||";
    public static final String RULE_TYPE_SCHEMA_RULE = "schemaRule";
    public static final String SOURCE_URI_MAP = "sourceURIMap";

    public static final String RULE_TYPE_STRATEGY = "strategy";
    public static final String RULE_TYPE_XPATH = "/rule/ruleType";
    public static final String APPROVED_WARNING_RULES = "approvedWarningRules";
    public static final String FORM_RULE = "formRule";
    public static final String STARTS_WITH_PERCENTAGE = "'%' || ";
    public static final String TRANSACTION_DOC_CONTENTS = "transactionDocContents";

    /**
     * Rule Types Constants
     */
    public static final String SORTING_RULE = "sortingRule"; // Used in Inventory Service
    public static final String FILTER_RULE = "filterRule"; // Used in Inventory Service

    /**
     * RuleSet Constants
     */
    public static final String RULE_SET_PREFIX = "/ucbos/ruleset/";
    public static final String RULE_SET_TYPE_ERROR = "error";
    public static final String RULE_SET_TYPE_WARNING = "warning";
    public static final String RULE_SET_TYPE_COMBINED = "combined";
    public static final String RULE_SET_NAME = "ruleSetName";
    public static final String RULES_AND_WORKFLOWS = "rulesandworkflows";
    public static final String IS_FIRST_SUBMIT = "isfirstsubmit";
    public static final String EVERY = "every";
    public static final String SOME = "some";
    public static final String FAILED_TO_EVALUATE_CONDITION = "Failed to Evaluate Condition. Exception";
    public static final String CONDITION_EXPRESSION_EVALUATION_FAILED = "Condition expression evaluation failed";
    public static final String RESULT = "Result {}";
    public static final String FAILED_TO_EVALUATE_RULE = "Failed to Evaluate Rule";
    public static final String EVALUATED_RULE_CONDITION_SCHEMA_TO_SCHEMA =
        "Evaluated Rule Condition Schema to Schema {}";
    public static final String CONDITION_EVALUATED_AND_OUTCOME_IS = "Condition evaluated and outcome is {} ";
    public static final String DIV_WITH_VALUE = ") div 100))";
    public static final String DOLLAR_RHS_VALUE = "($rhsValue)";
    public static final String DOLLAR_NUM = "($num) ";
    public static final String DOLLAR_VALUE = "($value)";

    /**
     * Menu Config Constants
     */
    public static final String MENU_CONFIG_PREFIX = "/ucbos/menuconfig/";

    /**
     * Dashboard Constants
     */
    public static final String DASHBOARD_URI_PREFIX = "/ucbos/uilayout/";
    public static final String DASHBOARD_URI_SUFFIX = "/dashboarddetail";
    public static final String DASHBOARD_TYPE_SERVICE = "service";
    public static final String DASHBOARD_TYPE_HOME = "home";
    public static final String DASHBOARD_TYPE_MODULE = "module";
    public static final String ENTITY_SCHEMA_NAME = "Schema Name";
    public static final String DASHBOARD_TYPE = "dashboardType";
    public static final String DASHBOARD_DETAIL = "dashboardDetail";
    public static final String WIDGET_FLOW = "widgetFlow";
    public static final String WIDGET_DETAIL = "widgetDetail";
    public static final String SERVICE_DASHBOARD_PREFIX = "/ucbos/uilayout/service/";
    public static final String MODULE_DASHBOARD_PREFIX = "/ucbos/uilayout/module/";
    public static final String HOME_DASHBOARD_PREFIX = "/ucbos/uilayout/home/";
    public static final String DASHBOARD_WIDGET_FLOW_ADD = "add";
    public static final String DASHBOARD_WIDGET_FLOW_EDIT = "edit";
    public static final String DASHBOARD_WIDGET_FLOW_DELETE = "delete";
    public static final String SINGLE_QUOTE_WITH_COMMA = "','";
    public static final String IMAGE_FILE_NAME = "imageFileName";
    public static final String DASHBOARD_LAYOUT = "dashboardLayout";
    public static final String DASHBOARD_PROPAGATION_DETAILS = "dashboardPropagationDetails";
    public static final String USER_GROUP_DASHBOARD_URI_PREFIX = "/ucbos/usergrouplayout";
    public static final String USER_GROUP_DASHBOARD_DRAFT_URI_PREFIX = "/ucbos/draftusergrouplayout";
    public static final String USER_GROUP_DASHBOARD_PROPAGATION = "dashboardpropagation";
    public static final String USER_GROUP_LAYOUT = "usergrouplayout";
    public static final String USER_GROUP_LAYOUT_DRAFT = "draftusergrouplayout";
    public static final String HOME_DASHBOARD = "homedashboard";
    public static final String MODULE_DASHBOARD = "moduledashboard";
    public static final String SERVICE_DASHBOARD = "servicedashboard";
    public static final String HAS_USER_DASHBOARD = "hasUserDashboard";
    public static final String HAS_USER_GROUP_DASHBOARD = "hasUserGroupDashboard";
    public static final String USER_DASHBOARD = "userDashboard";
    public static final String USER_GROUP_DASHBOARD = "userGroupDashboard";
    public static final String HAS_USERGROUP_DRAFT_DASHBOARD = "hasUserGroupDraftDashboard";
    public static final String USERGROUP_DRAFT_DASHBOARD = "userGroupDraftDashboard";
    public static final String PROPAGATE_AND_SAVE_DASHBOARD = "propagateAndSave";
    public static final String SERVICE_WIDGET_NAMES = "('dataservice','masterplannerservice','uploadservice',\n"
        + "'dynamicform','graphservice','crossrefservice','taskmanagerservice','calendarservice')";
    public static final String DASHBOARD_DETAIL_URI = "dashboarddetail";
    public static final String IS_CLONE_USER_GROUP = "isCloneUserGroup";

    public static final String LAYOUT = "layout";
    public static final String DASHBOARD = "dashboard";
    public static final String UILAYOUT = "uilayout";
    /**
     * Filter Constants
     */
    public static final String GRAPHICAL_VIEW_FILTER = "graphicalViewFilter";
    public static final String FILTER_PREFIX = "/ucbos/filter/";
    public static final String TRANSACTION_AUDIT_FILTER_PREFIX = "/ucbos/transactionAudit/filter/";
    public static final String INLINE_FILTER = "inlineFilter";

    public static final String REGULAR_FILTER = "regularFilter";
    public static final String INVALID_DATA_TYPE_FOUND_WITH_TYPE = "Invalid data type found {} ";
    public static final String INVALID_DATA_TYPE_FOUND = "Invalid data type found";
    public static final String BUILDING_QUERY_FOR_DATA_TYPE = "Building query for {} data type";
    public static final String PATH_VARIABLE_FILTER_NAME = "filterName";
    public static final String GRAPHICAL_VIEW_FILTER_PREFIX = "/ucbos/graphicalViewFilter/";
    public static final String GRAPHICAL_VIEW = "graphicalView";
    public static final String[] GRAPHICAL_VIEW_FILTER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, GRAPHICAL_VIEW_FILTER};

    /**
     * Indent Property Constants
     */
    public static final String INDENT_PROPERTY_KEY = "{http://xml.apache.org/xslt}indent-amount";
    public static final String INDENT_PROPERTY_VALUE = "2";

    /**
     * Triple Constants
     */
    public static final String OBJECT_NAME = "objectName";

    /**
     * Prefix Constants
     */
    public static final String PREFIX = "prefix";
    public static final String TRANS_DATA_ORIG_PREFIX = "/integration/files/original/";
    public static final String TRANS_DATA_PREFIX = "/integration/";
    public static final String TRANS_DATA_MEDIA_PREFIX = "/media/";
    public static final String EMAIL_TEMPLATE_PREFIX = "/ucbos/emailTemplate/";
    public static final String UPLOAD_DATA_MEDIA_PREFIX = "/uploadservicemedia/";

    /**
     * Collection Constants
     */
    public static final String[] TRANS_DATA_COLLECTION = {INTEGRATION_COLLECTION};
    public static final String ML_COLLECTION_INTEGRATION = "integration";

    /**
     * Filter Operator Constants
     */
    public static final String FILTER_OPERATOR_ENDS_WITH = "Ends-With";
    public static final String FILTER_OPERATOR_NOT_EQUALS_TO = "NOT_EQUALS";
    public static final String FILTER_OPERATOR_GREATER_THAN = "GREATER_THAN";
    public static final String FILTER_OPERATOR_LESSER_THAN = "LESSER_THAN";
    public static final String FILTER_OPERATOR_GREATER_THAN_OR_EQUALS = "GREATER_THAN_OR_EQUALS";
    public static final String FILTER_OPERATOR_LESSER_THAN_OR_EQUALS = "LESSER_THAN_OR_EQUALS";
    public static final String FILTER_OPERATOR_STARTS_WITH = "Starts-With";
    public static final String FILTER_OPERATOR_EQUALS = "EQUALS";
    public static final String FILTER_OPERATOR_IS_NULL = "IsNull";
    public static final String FILTER_OPERATOR_IS_NULL_OR_EQUALS = "IsNullOrEquals";
    public static final String FILTER_OPERATOR_IS_NOT_NULL = "IsNotNull";

    /**
     * Object Type Constants
     */
    public static final String OBJECT_TYPE_GRAPH = "/integration/objecttype";
    public static final String OBJECT_TYPE_IMAGE = "Image";
    public static final String OBJECT_TYPE_VIDEO = "Video";
    public static final String OBJECT_TYPE_ATTACHMENT = "Attachment";
    public static final String OBJECT_TYPE_DOCUMENT = "Document";
    public static final String OBJECT_TYPE_AUDIO = "Audio";
    public static final String OBJECT_TYPE_ZPL = "ZPL";
    public static final String OBJECT_TYPE_GLB = "glb";

    /**
     * URI's Constants
     */
    public static final String DOCUMENT_URIS = "documentUris";
    public static final String DOCUMENT_URI = "documentUri";
    public static final String DOCUMENT_DATA = "documentData";
    public static final String DETAIL_IDENTIFIER = "detailIdentifier";
    public static final String SCHEMA_OBJECT_URI = "schemaObjectUri";
    public static final String OBJECT_URI_GRAPH = "/integration/objecturi";
    public static final String DRAFT_OBJECT_URI = "draftObjectURI";
    public static final String TABLE_DATA = "tableData";
    public static final String NEW_DOC_URI = "newDocUri";

    /**
     * DatatypeConfigurationException Constants
     */
    public static final String JSON_DATATYPE = "json";
    public static final String PARQUET_DATATYPE = "parquet";
    public static final String XML_DATATYPE = "xml";
    public static final String EDI_DATATYPE = "edi";
    public static final String TEXT_DATATYPE = "txt";
    public static final String DELIMITED_DATATYPE = "delimitedfile";
    public static final String XLS_DATATYPE = "xls";
    public static final String XLSX_DATATYPE = "xlsx";
    public static final String BINARY_DATATYPE = "binary";

    /**
     * Image extension constants
     */
    public static final String JPG = "jpg";
    public static final String PNG = "png";
    public static final String JPEG = "jpeg";

    /**
     * JasperReport Element Constants
     */
    public static final String TEXT_FIELD = "textField";
    public static final String STATIC_TEXT = "staticText";
    public static final String LINE = "line";
    public static final String RECTANGLE = "rectangle";
    public static final String IMAGE = "image";
    public static final String BARCODE = "barcode";
    public static final String TABLE = "table";

    /**
     * MISC Constants
     */
    public static final String SUFFIX = "suffix";
    public static final String UI_JSON = "/uijson";
    public static final String XSD_JSON = "/xsdjson";
    public static final String UCBOS_SCHEMA_PREFIX = "/ucbos/schema/";
    public static final String SCHEMA_PREFIX = "/schema";
    public static final String XSD_SUFFIX = "/xsd";
    public static final String XML_SUFFIX = "/xml";
    public static final String MODULE_NAME = "moduleName";
    public static final String SERVICE_NAME = "serviceName";
    public static final String FILTER_ACTION = "filterAction";
    public static final String UTF_8 = "UTF-8";
    public static final String DELIMITER_STRING = "-";
    public static final String FILE_SEPARATOR = "/";
    public static final String ANY_LEVEL_XPATH_SEPARATOR = "//";
    public static final String ANY_LEVEL_CHILD_XPATH_SEPARATOR = "/*/";
    public static final String SCHEMA_NAME1 = "schemaName1";
    public static final String SCHEMA_NAME2 = "schemaName2";
    public static final String FILTER_TYPE = "filterType";
    public static final String WIDGET_NAME = "widgetName";
    public static final String WIDGET_FLOW_TYPE = "widgetFlowType";
    public static final String FORM_ACTION = "formAction";
    public static final String ACTION = "action";
    public static final String LINKED_OBJECT_TYPE = "linkedObjectType";
    public static final String SEGMENT_CODE = "segmentCode";
    public static final String PREVIOUS_ACTION = "previousAction";
    public static final String SKIP_VALIDATION = "skipValidation";
    public static final String UCBOS_EXPORT_TYPE = "ucbosExport";
    public static final String USER_NAME = "userName";
    public static final String USER_TIMEZONE = "userTimezone";
    public static final String HARD_REFRESH = "hardRefresh";
    public static final String UCBOS_SSL_CERTIFICATE_PREFIX = "/ucbos/sslcertificate/";
    public static final String ARIAL = "Arial";
    public static final String AND_OPERATOR_CONSTANT = "and";
    public static final String OR_OPERATOR_CONSTANT = "or";
    public static final String DATE_TYPE_FORMAT = "yyyy-MM-dd";
    public static final String YEAR_FORMAT = "yyyy";
    public static final String TIME_FORMAT = "HH:mm:ss";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
    public static final String ISO_DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    public static final String YEAR = "1899";
    public static final String APPDATA_DATATYPE_NAME_XPATH = "/appdata/datatype/datatypename";
    public static final String APPDATA_DATATYPE_NAME_DAY = "day";
    public static final String APPDATA_DATATYPE_NAME_TIMEZONE = "timezone";
    public static final String APPDATA_DATATYPE_NAME_CURRENCY = "currency";
    public static final String APPDATA_DATA_VALUE_CODE = "code";
    public static final String ZIP_FILE_EXTENSION = ".zip";
    public static final String DATE_TYPE_SAMPLE_DATA = " Sample: 2020-12-15";
    public static final String CURRENCY_TYPE_SAMPLE_DATA =
        "Number followed by White Space followed by Currency Code--> Sample: 1000.23 USD OR 2050 USD";
    public static final String TIME_TYPE_SAMPLE_DATA = " Sample: 13:25:32";
    public static final String BOOLEAN_TYPE_SAMPLE_DATA = "Boolean Type Data--> Sample: True OR False";
    public static final String PERCENTAGE_TYPE_SAMPLE_DATA = "Integer Type Data from 0 to 100 (Both Inclusive)";
    public static final String TIMEZONE_TYPE_SAMPLE_DATA = "TimeZone--> Sample: America/New_York or Etc/GMT-4";
    public static final String STRING_TYPE_SAMPLE_DATA = "String Type Data";
    public static final String CITY_TYPE_SAMPLE_DATA = "City Name--> Sample: Atlanta";
    public static final String LATITUDE_TYPE_SAMPLE_DATA = "Latitude Range -90 to 90-->Sample: 35.929673";
    public static final String LONGITUDE_TYPE_SAMPLE_DATA = "Longitude Range -180 to 180-->Sample: -78.948237";
    public static final String DATE_TIME_TYPE_SAMPLE_DATA = " Sample: 2020-12-15T13:25:32";
    public static final String STATE_TYPE_SAMPLE_DATA = "State Name--> Sample: Georgia";
    public static final String COUNTRY_TYPE_SAMPLE_DATA = "Country Name--> Sample: United States";
    public static final String POSTAL_CODE_TYPE_SAMPLE_DATA = "Postal Code OR Zip Code--> Sample: 30339";
    public static final String ADDRESS_TYPE_SAMPLE_DATA =
        "Address Type Data--> Sample: 1000 Parkwood Circle, Suite 950";
    public static final String HYPERLINK_TYPE_SAMPLE_DATA = "Hyperlink Type Data--> Sample: https://www.ucbos.com";
    public static final String DAY_TYPE_SAMPLE_DATA = "WeekDay Name--> Sample: Monday";
    public static final String TWO_VALUE_LIST_TYPE_SAMPLE_DATA = "Pipe Operator(|) seterated Key Value and Comma(,) "
        + "seperated Entry--> Sample: Key-1|Value-1,Key-2|Value-2,Key-3|Value-3";
    public static final String LIST_TYPE_SAMPLE_DATA =
        "Comma(,) Seperated Values--> Sample: Value-1,Value-2,Value-3,Value-4";
    public static final String INTEGER_TYPE_SAMPLE_DATA =
        "Integer Type Data from -2147483648 to 2147483647 (Both Inclusive)";
    public static final String NUMERIC_WITH_DECIMALS_TYPE_SAMPLE_DATA =
        "Numeric With Decimals Type Data--> Sample: 200.54";
    public static final String EMAIL_TYPE_SAMPLE_DATA = "Email Type Data--> Sample: inquiries@ucbos.com";
    public static final String PASS_WORD_TYPE_SAMPLE_DATA =
        "Password should be greater than 6 or less than 16 characters";
    public static final String ENTITY_ATTRIBUTE_NAME_SAMPLE_DATA = "Entity Attribute Name";
    public static final String ENTITY_ATTRIBUTE_TYPE_SAMPLE_DATA = "Entity Attribute Type";
    public static final String SAMPLE_DATA = "Sample Data";
    public static final String ROLES_SELECTED = "rolesSelected";
    public static final String GROUPS_SELECTED = "groupsSelected";
    public static final String USERS_SELECTED = "usersSelected";
    public static final String SYSTEM_CREATED = "System Created";
    public static final String TOKENIZER = "_:SPACE:_";
    public static final String UNDERSCORE_SPACE_TOKENIZER = "__SPACE__";
    public static final String SOURCE_TYPE_INTEGRATION = "Integration";
    public static final String SOURCE_TYPE_USER = "User";
    public static final String SOURCE_TYPE_CRUD = "CRUD";
    public static final String SOURCE_TYPE_FORM = "Form";
    public static final String OR_CONSTANT = "or";
    public static final String SCHEMA_CONSTANT = "schema";
    public static final String BLANK_CONSTANT = "blankvalue";
    public static final String DEFAULT_CONSTANT = "default";
    public static final String AUTH_PASS_WORD = "password";
    public static final String AUTH_USERNAME = "username";
    public static final String SPLITTER_CONFIG = "splitterConfig";
    public static final String SPLITTER_CONFIG_NONE = "none";
    public static final String SIMPLE_DATE_TIME_FORMAT = "yyyyMMddHHmmssSSS";
    public static final String UNDERSCORE_SEPARATOR = "_";
    public static final String PARAMETER_MARKER = "?";
    public static final String GROUPING_REPLACER = "$1$3";
    public static final String SUCCESS = "Success";
    public static final String FAILED = "Failed";
    public static final String JDBC_CONNECTION_FAILURE = "JDBC Connection Failure";
    public static final String CHARACTER_DOT = ".";
    public static final String CHARACTER_AMPERSAND = "&";
    public static final String AMPERSAND_CHARACTER_REFERENCE = "&amp;";
    public static final boolean BOOLEAN_TRUE = true;
    public static final boolean BOOLEAN_FALSE = false;
    public static final String DELIMITED_FILE_SEPARATOR = "DelimitedFileSeparator";
    public static final String FILE_EXTENSION = "fileExtension";
    public static final String ENVIRONMENT_VARIABLE_HOSTNAME = "HOSTNAME";
    public static final String QUEUE = "Queue";
    public static final String INDEX = "index";
    public static final int DATE_TIME_END_INDEX = 19;
    public static final String DATETIME = "dateTime";
    public static final String EQUALS_OPERATOR = "=";
    public static final String SINGLE_QUOTE = "''";
    public static final String APOSTROPHE = "'";
    public static final String ADD_USER_GROUP_LIST = "addUserGroupList";
    public static final String REMOVE_USER_GROUP_LIST = "removeUserGroupList";
    public static final String OBJECTS_OPEN_TAG = "<objects>";
    public static final String OBJECTS_CLOSE_TAG = "</objects>";
    public static final String OBJECT_RESULT_URI = "/objects/result";
    public static final String OBJECT_DOCUMENT_URI = "/objects/result/documenturi";
    public static final String FAILED_UPDATE_NAMES = "failedUpdateNames";
    public static final String SELECTED_ROWS = "selectedRows";

    /**
     * UCBOS User constants
     */
    public static final String USER_MODULE_SERVICE_ORDERING_MAP = "moduleServiceOrderingMap";
    public static final String USER_GROUPING_MAP = "groupingMap";

    /**
     * UCBOS API Schema Mapping constants
     */
    public static final String API_SCHEMA_MAPPING_PREFIX = "/ucbos/apischemamapping/";
    public static final String API_SCHEMA_MAPPING_SCHEMA_NAME_XPATH = "/apiSchemaMapping/schemaName";
    public static final String API_SCHEMA_MAPPING_API_DEFINITION_NAME_XPATH = "/mapping/sourceName";
    public static final String API_SCHEMA_MAPPING_NAME = "API Schema Mapping Name";
    public static final String PRIMARY_API_SCHEMA_MAPPING_NAME = "Primary API Schema Mapping Name";
    public static final String CROSS_LINKED_API_SCHEMA_MAPPING_NAMES = "Cross Linked API Schema Mapping Names";
    public static final String COMBINED_SCHEMA_BODY = "Combined Request Body";

    public static final String API_SCHEMA_MAPPING_NAME_XPATH = "/mapping/name";
    public static final String API_RESPONSE_TYPE_ELEMENT = "element";
    public static final String API_RESPONSE_TYPE_DOCUMENT = "document";

    /**
     * UCBOS Service Types
     */
    public static final String DATA_SERVICE = "dataservice";
    public static final String MASTER_PLANNER_SERVICE = "masterplannerservice";
    public static final String INSTANCE_SERVICE = "instanceservice";
    public static final String UPLOAD_SERVICE = "uploadservice";
    public static final String FORM_EXECUTION_SERVICE = "formexecutionservice";
    public static final String GRAPH_SERVICE = "graphservice";
    public static final String CROSS_REFERENCE_SERVICE = "crossrefservice";
    public static final String TASK_SCHEDULER_SERVICE = "taskschedulerservice";
    public static final String TASK_MANAGER_SERVICE = "taskmanagerservice";
    public static final String CALENDAR_SERVICE = "calendarservice";
    public static final String SCHEMA_TO_SCHEMA_SERVICE = "schematoschemaservice";
    public static final String DYNAMIC_FORM = "dynamicform";
    public static final List<String> SERVICE_WIDGET_SUB_TYPES = List.of(BaseConstants.DATA_SERVICE,
        BaseConstants.MASTER_PLANNER_SERVICE, BaseConstants.INSTANCE_SERVICE, BaseConstants.UPLOAD_SERVICE,
        BaseConstants.GRAPH_SERVICE, BaseConstants.CROSS_REFERENCE_SERVICE, BaseConstants.TASK_MANAGER_SERVICE,
        BaseConstants.CALENDAR_SERVICE, BaseConstants.DYNAMIC_FORM);
    public static final List<String> QUERY_WIDGET_SUB_TYPES = List.of("Value", "Bar", "linechart", "piechart",
        "donutchart", "areachart", "gauge", TABLE, "stackedbar", "horizon", "scatterchart", "radar", "histogram",
        "multiVariant", "waterfall", "progressbar", MULTI_WIDGET);
    public static final List<String> REST_WIDGET_SUB_TYPES = List.of("petroleumgasprice", "weather");

    /**
     * Data Service Actions
     */
    public static final String MEDIA_ATTACHMENTS = "getMediaAttachments";
    public static final String UPLOADED_MEDIA_CONTENTS = "readUploadedMediaContents";
    public static final String CROSS_LINKED_SCHEMA_DETAILS = "getCrossLinkedMasterSchemaDetails";
    public static final String MASTER_SCHEMA_NAMES = "getCrossLinkedMasterSchemaNames";
    public static final String CROSS_LINKED_DETAILS = "getCrossSchemaDetailsforMasterSchemaName";
    public static final String CROSS_SCHEMA_LINKED_DETAILS = "getCrossSchemaDetailsforMasterSchema";
    public static final String SAVE_XML = "saveXML";
    public static final String MEDIA_RECORD_COUNT = "getMediaRecordsCount";
    public static final String RETRIEVE_LOCATION = "retrieveLocation";
    public static final String SOURCE_SCHEMA_NAME = "sourceSchemaName";
    public static final String TARGET_SCHEMA_NAME = "targetSchemaName";
    public static final String APPLY_RESTRICTION = "applyRestriction";
    public static final String MEDIA_ATTACHMENT_LABEL = "attachmentLabel";
    public static final String ACTION_BUTTON_DETAIL = "actionButtonDetail";
    public static final String EXPORT = "export";
    public static final String CREATE = "create";
    public static final String SMART_ANALYTICS = "smartAnalytics";
    public static final String ANALYTICS_ACTION = "analyticsAction";
    public static final String SMART_PLANNING_ACTION = "smartPlanningAction";
    public static final String QUERY_RESULT_MAP = "queryResultMap";
    public static final String USER_INPUT_MAP = "userInputMap";
    public static final String EXECUTE_SMART_PLANNING_QUERY = "executeSmartPlanningQuery";
    public static final String EXECUTE_SMART_PLANNING_EXPRESSION = "executeSmartPlanningExpression";
    public static final String ACTION_PARAM_SET_NAME = "actionParamSetName";
    public static final String IS_SELECT_ALL = "isSelectAll";
    public static final String UNCHECKED_DOCUMENT_URIS = "unCheckedDocumentUris";
    public static final String PRIMARY_SCHEMA_UB_FILTER = "primarySchemaUBFilter";
    public static final String PRIMARY_SCHEMA_HIERARCHY_ACCESS_LEVELS = "primarySchemaHierarchyAccessLevels";
    public static final String CROSS_LINK_QUERY = "crossLinkQuery";
    public static final String PRIMARY_SCHEMA_NAME = "PrimarySchemaName";
    public static final String IS_SECONDARY_SCHEMA_WIDGET = "isSecondarySchemaWidget";

    public static final String IS_PRIMARY_SCHEMA_WIDGET = "isPrimarySchemaWidget";
    public static final String SOURCE_SCHEMA_URI_LIST = "sourceSchemaUriList";
    public static final String SECONDARY_WIDGET_NAME = "secondaryWidgetName";
    public static final String IMPORT = "import";
    public static final String FAILED_DOCUMENT_LIST = "failedDocumentList";

    /**
     * Schema service actions
     */
    public static final String LIST_VIEW_FOR_MASTER_SCHEMA = "getListViewforMasterSchema";
    public static final String DETAIL_VIEW_FOR_MASTER_SCHEMA = "getDetailViewForMasterSchema";
    public static final String NEW_ACTION = "newAction";
    public static final String ADD_TO_ACTION1 = "addTo";
    public static final String ADD_TO_ACTION = "addToAction";
    public static final String SAVE_ACTION = "save";
    public static final String XML_DETAILS = "getXMLDetailsforMasterSchema";
    public static final String RETRIEVE_TASK_OBJECTS = "retrieveTaskObjects";
    public static final String TARGET_DOCUMENT_URI = "targetDocumentUri";
    public static final String SELECT_ALL = "selectAll";
    public static final String SELECT = "select";
    public static final String EXCEPT = "except";
    public static final String DRAFT_CREATION = "draftCreation";
    public static final String FREE_MODE = "Free";
    public static final String SAFE_MODE = "Safe";
    public static final String STRICT_MODE = "Strict";

    /**
     * Task Service Constants
     */
    public static final String ADD_TARGET_SCHEMA_OBJECTS = "addTargetSchemaObjects";
    public static final String UPDATE_TARGET_SCHEMA_OBJECTS_STATUS = "updateTargetSchemaObjectStatus";
    public static final String TASK_STATUS = "taskstatus";
    public static final String ASSIGN_TARGET_SCHEMA_OBJECTS = "assignTargetSchemaObjects";
    public static final String DELETE_TARGET_SCHEMA_OBJECTS = "deleteTargetSchemaObjects";
    public static final String START_DATE_TIME = "startDateTime";
    public static final String DURATION = "duration";
    public static final String SELECTED_USER = "selectedUserName";
    public static final String SELECTED_USER_GROUP_NAME = "selectedUserGroupName";
    public static final String TASK_STATUS_ASSIGNED = "Assigned";
    public static final String TASK_STATUS_OPEN = "Open";
    public static final String TASK_SERVICE_SCHEDULED_TIME_OFFSET_ATTRIBUTE = "Scheduled Date Time Offset";
    public static final String TASK_SERVICE_SCHEDULED_TIME_ATTRIBUTE = "Scheduled Time";
    public static final String TASK_SERVICE_DURATION_ATTRIBUTE = "Duration";
    public static final String TASK_SERVICE_USER_NAME_ATTRIBUTE = "Username";
    public static final String TASK_SERVICE_USER_GROUP_NAME_ATTRIBUTE = "User Group Name";
    public static final String VALIDATE_TASK_ASSIGNMENT = "validateTaskAssigned";
    public static final String TASK_ASSIGNED_SUCCESSFULLY = "Task Assigned Successfully";
    public static final String TASK_ASSIGN_FAILED = "Failed To Assign Task";
    public static final String IS_DOWNLOAD = "isDownload";
    public static final String FAILED_TO_RETRIEVE_SCHEMA_OBJECTS_EXCEPTION =
        "Failed to Retrieve Schema Objects, Exception";
    public static final String FAILED_TO_RETRIEVE_SCHEMA_OBJECTS = "Failed to Retrieve Schema Objects";

    /**
     * Instance service actions
     */
    public static final String CREATE_INSTANCE = "createInstance";
    public static final String UPDATE_INSTANCE = "updateInstance";
    public static final String INSTANCE_EXISTS = "instanceExists";
    public static final String UPLOAD_EXCEL = "uploadExcel";
    public static final String RETRIEVE_ALL_INSTANCES = "retrieveAllInstances";
    public static final String RETRIEVE_INSTANCE_DETAILS = "retrieveInstanceDetails";
    public static final String RETRIEVE_INSTANCE_ATTACHMENTS = "retrieveInstanceAttachments";
    public static final String ENTITY_INSTANCE_ATTRIBUTE_TYPE = "entityInstanceAttributeType";
    public static final String ENTITY_INSTANCE_ATTRIBUTE_NAME = "entityInstanceAttributeName";
    public static final String ENTITY_INSTANCE_ATTRIBUTES_PREFIX = "/entityinstance/entityinstanceattributes/";
    public static final String ENTITY_ATTRIBUTE_STRING_VALUE_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/stringValue";
    public static final String ENTITY_ATTRIBUTE_INTEGER_VALUE_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/integerValue";
    public static final String ENTITY_ATTRIBUTE_BOOLEAN_VALUE_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/booleanValue";
    public static final String ENTITY_ATTRIBUTE_DECIMAL_VALUE_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/decimalValue";
    public static final String ENTITY_INSTANCE_ATTRIBUTE_NAME_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/entityInstanceAttributeName";
    public static final String ENTITY_ATTRIBUTE_LIST_VALUE_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/listValue";
    public static final String ENTITY_ATTRIBUTE_TWOVALUELIST_VALUE_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/valueMap";
    public static final String ENTITY_ATTRIBUTE_PDF_IMG_VALUE_XPATH = ENTITY_INSTANCE_ATTRIBUTES_PREFIX
        + "entityinstanceattribute/uploadedDocContents";
    public static final String VALUE_CONSTANT = "value";
    public static final String ENTITY_ATTRIBUTE_SAMPLE_DATA = "SampleData";
    public static final String LOOP_TYPE = "Loop Type";
    public static final String LOOP_TYPE_OBJECT = "Object";
    public static final String LOOP_TYPE_DETAIL = "Detail";
    public static final String DETAIL_ELEMENT_XPATH = "Detail Element";
    public static final String DOCUMENT_URI_LIST_TO_LOOP = "docUriListToLoop_";
    public static final String ELEMENT_XPATH = "Loop by Element Value";

    public static final String MAIN_INPUT_PARAM = "mainInputParam";

    public static final String LOOP_SCHEMA = "loopSchema";

    public static final String DOCUMENT_URI_LIST = "documentUriList";
    public static final String DOCUMENT_URI_LIST_2 = "documentURIList";

    /**
     * Form Execution Service Actions
     */
    public static final String PREFILL_ACTION = "prefillAction";
    public static final String POST_FILL_ACTION = "postfillAction";
    public static final String BUTTON_ACTION = "buttonAction";
    public static final String SKIP_ACTION = "skipAction";
    public static final String SUBFORM_ACTION = "subformAction";
    public static final String EXCLUDE_LIST = "excludeList";
    public static final String SUBFORM_ACTION_DYNAMIC_QUERY = "dynamicquery";
    public static final String SUB_FORM_ACTION_API_DEFINITION = "apidefinition";
    public static final String FORM_EXECUTION_DATA = "formExecutionData";
    public static final String FORM_CONFIG_NAME = "formConfigName";
    public static final String DYNAMIC_QUERY_RESPONSE = "dynamicQueryResponse";
    public static final String INPUT_PARAMS = "inputParams";
    public static final String FORM_PARAMS_MAP = "paramsMap";
    public static final String ENTITY_ACTION = "entityAction";
    public static final String RESTRICTION_ACTION = "restrictionAction";
    public static final String EVALUATE_AND_UPDATE_ACTION = "evaluateandupdateAction";
    public static final String RULE_ACTION = "ruleAction";
    public static final String RULESET_ACTION = "rulesetAction";
    public static final String API_ACTION = "apiAction";
    public static final String BASE_FUNCTION_ACTION = "basefunctionAction";
    public static final String WORKFLOW_ACTION = "workflowAction";
    public static final String COMPUTE_ACTION = "computeAction";
    public static final String POST_FILL_ACTION_LIST = "postFillActionList";
    public static final String ACTION_SUFFIX = "Action";
    public static final String SERVICE_ACTION = "serviceAction";
    public static final String SERVICE_ACTION_DETAILS = "serviceActionDetails";
    public static final String OPERANDS = "Operands";
    public static final String FORM_FIELD_NAME = "formFieldName";
    public static final String OCR_ACTION = "ocrAction";
    public static final String FORM_OCR_MAPPING_NAME = "formOCRMappingName";
    public static final String OCR_MODEL_NAME = "ocrModelName";
    public static final String OCR_RESPONSE = "ocrResponse";
    public static final String FORM_CONFIG_OCR_ATTACHMENTS = "formConfigOCRAttachments";
    public static final String ATTACHMENT_DETAILS = "attachmentDetails";
    public static final String VALIDATION_ACTION = "validationAction";
    public static final String FORM_VALIDATION_ACTION = "formValidationAction";
    public static final String IS_FIRST_TIME_SUBMIT = "isFirstTimeSubmit";

    /**
     * Asset Constants
     */
    public static final String ASSET_URI_PREFIX = "/ucbos/asset/";
    public static final String ASSET_SERVICE_URI_PREFIX = "/ucbos/asset/service/";
    public static final String ASSET_COMPANY_URI_PREFIX = "/ucbos/asset/company/";
    public static final String ASSET_MODULE_URI_PREFIX = "/ucbos/asset/module/";
    public static final String ASSET_REPORT_URI_PREFIX = "/ucbos/asset/service/report/";
    public static final String ASSET_TYPE_SERVICE = "service";
    public static final String ASSET_TYPE_MODULE = "module";
    public static final String ASSET_TYPE_COMPANY = "company";
    public static final String ASSET_TYPE_SCHEMA = "schema";
    public static final String ASSET_TYPE_REPORT = "report";
    public static final String ASSET_TYPE_WIDGET = "widget";
    public static final String ASSET_TYPE_COMPANY_LOGIN_PAGE_LOGO = "companyloginpagelogo";

    /**
     * APIDefinition Constants
     */
    public static final String API_DEFINITION_PREFIX = "/ucbos/apidefinition/";
    public static final String API_DEFINITION_ELEMENT = "apiDefinitionName";
    public static final String API_DEFINITION = "apidefinition";
    public static final String[] API_DEFINITION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, API_DEFINITION};
    public static final String FORM_API_MAPPING_FORM_NAME_XPATH = "/formAPIMapping/formName";
    public static final String FORM_API_MAPPING_API_DEFINITION_NAME_XPATH = "/formAPIMapping/apiDefinitionName";
    public static final String FORM_API_MAPPING_NAME_XPATH = "/formAPIMapping/formAPIMappingName";
    public static final String API_RESPONSE = "apiResponse";
    public static final String RUNTIME_AUTH_CUSTOM_FIELDS = "runtimeAuthCustomFields";
    public static final String BODY = "body";
    public static final String TOKEN_MASKED_VALUE = "*****";
    public static final String ACCESS_TOKEN = "access_token";
    public static final String EXPIRES_IN = "expires_in";
    public static final String REFRESH_TOKEN = "refresh_token";
    public static final String CLIENT_ID_REPONSE_KEY = "client_id";
    public static final String CLIENT_SECRET_RESPONSE_KEY = "client_secret";
    public static final String RESPONSE_CONFIG_VARIABLES = "ResponseConfigVariables";
    public static final String WORKFLOW_VARIABLE = "Workflow Variable";
    public static final String VARIABLE_PREFIX = "${";
    public static final String ACCESS_TOKEN_JSON_PATH = "$.access_token";
    public static final String EXPIRES_IN_JSON_PATH = "$.expires_in";
    public static final String REFRESH_TOKEN_JSON_PATH = "$.refresh_token";
    public static final String SEND_AS_BASIC_AUTH_HEADER = "Send as Basic Auth Header";
    public static final String SEND_CLIENT_CREDENTIALS_IN_BODY = "Send client credentials in Body";
    public static final String GRANT_TYPE_PASS_WORD = "Password Credentials";
    public static final String GRANT_TYPE_CLIENT_CREDENTIALS = "Client Credentials";
    public static final String REQUEST_VALUE_TYPE_INPUT = "input";
    public static final String REQUEST_VALUE_TYPE_PAYLOAD = "payload";
    public static final String API_DEFINITION_SERVICE = "APIDefinition";
    public static final String CLIENT_ID = "ClientID";
    public static final String CLIENT_SECRET = "ClientSecret";

    public static final String PAGINATED_TYPE = "paginatedType";
    public static final String MAX_RECORD_COUNT_VALUE = "maxRecordCountValue";
    public static final String MAX_RECORD_COUNT = "maxRecordCount";
    public static final String TOTAL_RECORDS = "totalRecords";
    public static final String START_INDEX = "startIndex";
    public static final String PAGE_LENGTH = "pageLength";
    public static final String BASE_URL = "baseURL";
    public static final String NEXT_PAGE_URL = "nextURL";
    public static final String PAGINATION_COUNT = "PaginationCount";
    public static final String PAGINATION_ONCOMPLETE = "PaginationOnComplete";
    public static final String SPLIT_TEMP_COUNT = "splitCount";
    public static final String API_DEFINITION_NAME_ELEMENT = "API Definition Name";
    public static final String DOCUMENT_URIS_SUFFIX = "_Document_URIS";

    public static final String AGGREGATE_FUNCTION_SUM = "sum";
    public static final String AGGREGATE_FUNCTION_SUBTRACT = "subtract";

    public static final String MEDIA_TYPE_SPREADSHEET = "spreadsheet";
    public static final String MEDIA_TYPE_EDI = "edi";
    public static final String MEDIA_TYPE_PARQUET = "parquet";
    public static final String APPLICATION_OCTET_STREAM = "application/octet-stream";
    public static final String APPLICATION_SPREADSHEEET_XLSX = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

    public static final String API_HTTP_METHOD = "method";
    public static final String API_REQUEST_URL = "url";
    public static final String API_CONTENT_TYPE = "contentType";
    public static final String API_CONTENT_LENGTH = "contentLength";
    public static final String API_RETRY_AFTER = "retryAfter";
    public static final String API_RESPONSE_BODY = "body";
    public static final String API_ELAPSED_TIME = "elapsedTime";
    public static final String API_CORRELATION_ID = "xCorrelationID";
    public static final String API_TIMESTAMP = "timestamp";
    public static final String API_RATE_LIMIT = "xRateLimitLimit";
    public static final String API_RATE_LIMIT_REMAINING = "xRateLimitRemaining";
    public static final String API_REMOTE_ADDRESS = "remoteAddress";
    public static final String API_DEFINITION_ID = "apiDefinitionID";
    public static final String SWAGGER_SPEC_URI_PREFIX = "/ucbos/swaggerspec/";
    public static final String SWAGGER_SPEC_COLLECTION = "swaggerspec";
    public static final String SWAGGER_SERVICE = "swaggerservice";
    public static final String API_CONTENT_TYPE_KEY = "Content-Type";
    public static final String API_CONTENT_LENGTH_KEY = "Content-Length";
    public static final String API_RETRY_AFTER_KEY = "Retry-After";
    public static final String API_CORRELATION_ID_KEY = "X-Correlation-ID";
    public static final String API_RATE_LIMIT_KEY = "X-RateLimit-Limit";
    public static final String API_RATE_LIMIT_REMAINING_KEY = "X-RateLimit-Remaining";
    public static final String API_DEFINITION_ID_KEY = "API_DEFINITION_ID";
    public static final String API_REMOTE_ADDRESS_KEY = "X-Client-IP";

    /**
     * UploadFormBuilder Constants
     */
    public static final String UPLOAD_FORM_BUILDER_PREFIX = "/ucbos/uploadformbuilder/";

    /**
     * FormExecution Constants
     */
    public static final String RESULT_BEAN_OUTPUT = "output";

    /**
     * FormConfig Constants
     */
    public static final String FORM_DEFINITION_PREFIX = "/ucbos/formdefinition/";
    public static final String FORM_CONFIG_PREFIX = "/ucbos/formconfig/";
    public static final String TABLE_SCHEMA_NAMES = "tableSchemaNames";
    public static final String DATA_SERVICE_ACTION = "dataServiceAction";
    public static final String ACTION_BUTTONS = "actionButtons";

    /**
     * Upload Service Constant
     */
    public static final String LINK_ATTACHMENT = "linkAttachment";
    public static final String ATTACHMENT_DELETE_TYPE_LINKAGE = "linkage";
    public static final String ATTACHMENT_URI = "attachmentUri";
    public static final String LINK_OBJECT_URI = "schemaObjectUri";
    public static final String DELETE_TYPE = "deleteType";
    public static final String INPUT_TYPE_CONTENT = "content";
    public static final String ZPL_EXTENSION = ".zpl";
    public static final String FILE_EXTENSION_TEXT = ".txt";
    public static final int HEXADECIMAL_COLOR_CODE = 0x000000FF;
    public static final String ZPL_START_VALUE = "^XA ^FO0,0^GFA";
    public static final String ZPL_END_VALUE = "^FS^XZ";
    public static final String ZPL_EXT = "zpl";
    public static final String ATTACHMENT_NAME = "attachmentName";
    public static final String REQUEST_PARAM_ZPL_SIZE = "zplSize";
    public static final String APPDATA_ATTACHMENT_TYPE = "attachmenttype";
    public static final List<String> ATTACHMMENT_TYPE = List.of(BaseConstants.IMAGE, BaseConstants.OBJECT_TYPE_VIDEO,
        BaseConstants.OBJECT_TYPE_AUDIO.toLowerCase(), BaseConstants.REPORT_TYPE_DOCUMENT, BaseConstants.ZPL_EXT,
        BaseConstants.OBJECT_TYPE_GLB);
    /**
     * Cross-Reference Service Constant
     */
    public static final String SAVE_CROSS_REFERENCE = "saveCrossRef";
    public static final String RETRIEVE_CROSS_REFERENCE = "retrieveCrossRef";
    public static final String CHECK_CROSS_REFERENCE_EXISTS = "checkCrossRefExists";
    public static final String XREF_SCHEMA_ELEMENT_PATH = "xRefSchemaElementPath";
    public static final String XREF_SCHEMA_NAME = "xRefSchemaName";

    /**
     * Range Index Constants
     */
    public static final String PATH_RANGE_INDEX_FIELD = "range-path-index";
    public static final String ELEMENT_RANGE_INDEX_FIELD = "range-element-index";

    /**
     * HTML Tags Constants
     */
    public static final String HTML_LINE_BREAK = "<br/>";
    public static final String HTML_BOLD_OPEN_TAG = "<b>";
    public static final String HTML_BOLD_CLOSE_TAG = "</b>";
    public static final String HTML_BOLD_WITH_RED_FONT_TAG = "<b style=\"color:#DA1212\">";

    /**
     * Approval process constants
     */
    public static final String APPROVAL_PROCESS_INSTANCE_ID = "processInstanceId";
    public static final String APPROVAL_PROCESS_ACTIVITY_ID = "activityId";
    public static final String EXECUTION_ID = "executionId";
    public static final String RESULT_BEAN = "resultBean";
    public static final String APPROVAL_PROCESS_USER_APPROVED = "isUserApproved";
    public static final String APPROVAL_PROCESS_USER_REJECTED = "isUserRejected";
    public static final String APPROVAL_PROCESS_APPROVAL_ID = "approvalId";
    public static final String APPROVAL_PROCESS_MODIFIED_BY = "modifiedBy";
    public static final String APPROVAL_APPROVED_OBJECTS = "approvedObjects";
    public static final String APPROVAL_REJECTED_OBJECTS = "rejectedObjects";
    public static final String APPROVAL_PREFIX = "/ucbos/approval/";
    public static final String APPROVAL_SERVICE = "approval";
    public static final String APPROVAL_STATUS_UNREAD = "unread";
    public static final String APPROVAL_STATUS_READ = "read";
    public static final String APPROVAL_STATUS_PENDING = "Pending";
    public static final String APPROVAL_STATUS_APPROVED = "Approved";
    public static final String APPROVAL_STATUS_REJECTED = "Rejected";
    public static final String APPROVAL_STATUS = "approvalStatus";
    public static final String APPROVAL_TYPE_SCHEMA = "Schema";
    public static final String APPROVAL_USERNAME_XPATH = "/notification/userNames/userName";
    public static final String APPROVAL_STATUS_XPATH = "/notification/approvalStatus";
    public static final String APPROVAL_UNREAD_STATUS_CONSTANT = "unread";
    public static final String APPROVAL_USER_NAME_RELATIVE_XPATH = "userNames//userName";
    public static final String CREATE_APPROVAL_OBJECT_FAILURE_MESSAGE = "Failed to create Approval object";
    public static final String APPROVAL_PARAMS = "approvalParams";
    /**
     * CrossReference Constants
     */
    public static final String[] CROSS_REFERENCE_COLLECTION = {"crossreference", DASHBOARD_TYPE_SERVICE};
    public static final String CROSS_REFERENCE_URI_PREFIX = "/ucbos/crossreference/";
    public static final String CROSS_REFERENCE_ENTRY_XPATH = "/crossreference/codeValueMap/valueMap/entry";
    public static final String CROSS_REFERENCE_VALUE_MAP_XPATH = "/crossreference/codeValueMap/valueMap";

    /**
     * External API Authentication Constants
     */
    public static final String EXTERNAL_API_AUTHENTICATION_PREFIX = "/ucbos/externalapiauthentication/";
    public static final String EXTERNAL_API_AUTHENTICATION = "ExternalApiAuthentication";

    /**
     * Expression Constants
     */
    public static final String EXPRESSION_TYPE_FORM_DEFINITION = "form";
    public static final String EXPRESSION_TYPE_OCR = "ocr";
    public static final String EXPRESSION_OPERATOR_PLUS = "+";
    public static final String EXPRESSION_OPERATOR_MINUS = "-";
    public static final String EXPRESSION_OPERATOR_MULTIPLY = "*";
    public static final String EXPRESSION_OPERATOR_DIVIDE = "/";
    public static final String EXPRESSION_OPERATOR_GREATER_THAN = ">";
    public static final String EXPRESSION_OPERATOR_GREATER_THAN_EQUAL_TO = ">=";
    public static final String EXPRESSION_OPERATOR_LESSER_THAN = "<";
    public static final String EXPRESSION_OPERATOR_LESSER_THAN_EQUAL_TO = "<=";
    public static final String EXPRESSION_OPERATOR_NOT_EQUAL_TO = "!=";
    public static final String EXPRESSION_OPERATOR_EQUAL_TO = "=";
    public static final String EXPRESSION_NAME = "expressionName";
    public static final String EXPRESSION_RESPONSE = "expressionResponse";
    public static final String EXPRESSION_OPERATOR_DURATION = "duration";
    public static final String EXPRESSION_TYPE_CUSTOM = "custom";
    public static final String EVALUATE_AND_UPDATE_PREFIX = "/ucbos/evaluateandupdate/";
    public static final String EXPRESSION = "expression";
    public static final String IS_NULL = "Is null";
    public static final String IS_NOT_NULL = "Is not null";

    /**
     * Restriction Constants
     */
    public static final String RESTRICTION_PREFIX = "/ucbos/restriction/";
    public static final String RESTRICTION_NAME_XPATH = "/restriction/restrictionName";
    public static final String RESTRICTION_TYPE_XPATH = "/restriction/restrictionType";
    public static final String RESTRICTION_PARAM_NAME_XPATH = "/restriction/paramName";
    public static final String XREF_CONSTANT = "xref";
    public static final String HIERARCHY_CONSTANT = "hierarchy";
    public static final String ENTITY_CONSTANT = "entity";
    public static final String RESTRICTION_RESPONSE = "restrictionResponse";
    public static final String SUCCESSFULLY_RETRIEVED_VALUES = "Successfully Retrieved Values {}";

    /**
     * ComputeConfig Constants
     */
    public static final String COMPUTE_CONFIG_PREFIX = "/ucbos/computeconfig/";
    public static final String COMPUTE_RESPONSE = "computeResponse";
    public static final String COMPUTE_NAME_XPATH = "/computeConfig/computeConfigName";
    public static final String COMPUTE_FORM_CONFIG_NAME_XPATH = "/computeConfig/formConfigName";
    public static final String VARIABLE_LIST = "Variable List";

    /**
     * Vault Constants
     */
    public static final String VAULT_STORAGE_LOCAL = "local";

    /**
     * Translator Constants
     */
    public static final String TRANSLATOR_PREFIX = "/ucbos/translator/";
    public static final String TRANSLATOR_NAME_XPATH = "/translator/translatorName";
    public static final String TRANSLATOR_NAME = "translatorName";
    public static final String MULTIPLE_SINGLE_LINE_RECORD = "multiplesinglelinerecord";
    public static final String MULTILINE_SINGLE_RECORD = "multilinesinglerecord";
    public static final char OPEN_SQUARE_BRACKET_CHARACTER = '[';
    public static final String OPEN_SQUARE_BRACKET = "[";
    public static final char CLOSE_SQUARE_BRACKET_CHARACTER = ']';
    public static final String CLOSE_SQUARE_BRACKET = "]";
    public static final String COMMA = ",";
    public static final String FORWARD_SLASH = "/";
    public static final String EMPTY_STRING = "";
    public static final String ERROR_STRING = "*error*";
    public static final String START = "ST";
    public static final String INBOUND = "inbound";
    public static final String ENDPOINT_TYPE_OUTBOUND = "outbound";
    public static final String TYPE_INCREMENT_WORKFLOW_COUNT = "increment_workflow_count";
    public static final String TYPE_UPDATE_RESPONSE_STRING = "update_response_string";
    public static final String WORKFLOW_FAILURE_STATUS = "workflowFailureStatus";
    public static final String NODE_STATUS = "status";
    public static final int PRETTY_PRINT_INDENT_FACTOR = 4;
    public static final String TRANSLATOR_TYPE_XPATH = "/translator/translatorType";
    public static final String FILE_FORMAT_XPATH = "/translator/fileFormat";
    public static final String TRANSLATOR_SCHEMA_NAME_XPATH = "/translator/schemaName";
    public static final String FILE_FORMAT = "fileFormat";
    public static final String FILE_NAME = "fileName";
    public static final String TRANSLATED_SUFFIX = "_TRANSLATED";
    public static final String TRANSLATOR_FAILED = "Translator Failed";
    public static final String TRANSLATOR_SUCCESS = "Translation completed Successfully";
    public static final String NO_SINGLE_TRANSACTION_PROCESSED = "No single transaction processed";
    public static final String NO_SINGLE_TRANSACTION_PROCESSED_BODY = "<br/><b>No single transaction processed</b><br/";
    public static final String IGNORE_FIELD_FOR_TEXT = "$ignore$";
    public static final String COLON = ":";
    public static final String SEMI_COLON = ";";
    public static final String IGNORE = "ignore";
    public static final String SPACE = " ";
    public static final String MAPPING_MODEL = "mappingModel";
    public static final int SCHEMA_LENGTH = 7;
    public static final String NEW_LINE_CHARACTER = "\n";
    public static final String FLAT_FILE_SPACE_DELIMITER = "_:SPACE:_";
    public static final String DELIMITED_COMMA_REPLACEMENT_STRING = "_COMMA_";
    public static final String RECORD_PREFIX = "XYZ";
    public static final String[] TAG_START = {"<", "</"};
    public static final String TAG_END = ">";
    public static final String XMLNS_STRING = "xmlns";
    public static final String CARRIAGE_RETURN_AND_LINE_FEED = "\\r\\n";
    public static final Character TIDAL_CHARACTER = '~';
    public static final String ASTERISK = "*";
    public static final String NUMBER_ATTRIBUTE = "number";
    public static final String PIPE_SEPARATOR = "|";
    public static final String ESCAPE_CHARACTER = "\\";
    public static final String REPLACEMENT_STRING_FOR_COMPLEX_VALUE = "_:SPACE:_";
    public static final String DOUBLE_QUOTES = "\"";
    public static final String ESCAPED_DOUBLE_QUOTES = "\"\"";
    public static final String FULL_STOP = ".";
    public static final String OPEN_FLOWER_BRACKET = "{";
    public static final String CLOSE_FLOWER_BRACKET = "}";
    public static final String OPEN_ROUND_BRACKET = "(";
    public static final String CLOSE_ROUND_BRACKET = ")";
    public static final String OPEN_SQUARE_FLOWER_BRACKET = "[{";
    public static final String CLOSE_SQUARE_FLOWER_BRACKET = "}]";
    public static final String JSON_LIST_TYPE = "list";
    public static final String TRANSLATOR_ROW_INDICATOR = "rowIndicator";
    public static final int ROW_HEIGHT = 18;
    public static final int COLUMN_WIDTH = 13;
    public static final String PARENTHESIS = "(";
    public static final String TIME_FORMAT_PREFIX_WITH_PARENTHESIS = "HH(H)";
    public static final String TIME_FORMAT_PREFIX_TO_UPDATE = "H";
    public static final String EDI_SEGMENT_CODE = "<medi:segment segcode=\"";
    public static final String EDI_XML_TAG = "\" xmltag=\"";
    public static final String EDI_FIELD_XML_TAG = "<medi:field xmltag=\"";
    public static final String EDI_MIN_OCCURS = "\" minOccurs=\"0\"";
    public static final String EDI_MAX_OCCURS = " maxOccurs=\"-1\"";
    public static final String EDI_TRUNCATE = " truncatable=\"true\">\n";
    public static final String SMOOKS_RESOURCE_LIST = "</smooks-resource-list>";
    public static final String SMOOKS_RESOURCE_LIST_XMLNS =
        "<smooks-resource-list xmlns=\"http://www.milyn.org/xsd/smooks-1.1.xsd\" ";
    public static final String PARAM = "</param>\r\n";
    public static final String PARAM_CLOSING_TAG = "</param>";
    public static final String XSL_TEXT_OPENING_TAG = "<xsl:text>";
    public static final String XSL_TEXT_CLOSING_TAG = "</xsl:text>\r\n";
    public static final String VERSION_OF_XML = "<?xml version=\"1.0\"?>\r\n";
    public static final String OPENING_AND_CLOSING_XSL_TEXT = "<xsl:text>&#xA;</xsl:text>\r\n";
    public static final String XSL_FOR_EACH_OPENING_TAG = "<xsl:for-each select=\"";
    public static final String XSL_FOR_EACH_CLOSING_TAG = "</xsl:for-each>\r\n";
    public static final String GENERATED_SMOOKS_CONFIG_XML = "Generated smooksConfigXML {}";
    public static final String UNSUPPORTED_FILE_FORMAT_TYPE_WARN_MESSAGE = "Unsupported File Format Type {}. ";
    public static final String NEW_LINE_ADDING = ">\r\n";
    public static final String XLS_FOR_EACH_SELECT = "<xsl:for-each select=\"";
    public static final String XLS_TEXT_START = "<xsl:text>";
    public static final String XLS_TEXT_END = "</xsl:text>\r\n";
    public static final String STAR_WITH_XLS_TEXT = "<xsl:text>*</xsl:text>\r\n";
    public static final String TERMINATION_WITH_XLS_TEXT = "<xsl:text>~</xsl:text>\r\n";
    public static final String END_OF_LINE_FOR_XLS = "<xsl:text>&#xA;</xsl:text>\r\n";
    public static final String XLS_FOR_EACH_END = "</xsl:for-each>\r\n";
    public static final String XLS_VALUE_SELECT = "<xsl:value-of select=\"";
    public static final String XLS_VALUE_SELECT_CLOSE = "\"/>";
    public static final String CARRIAGE_RETURN_WITH_CLOSE_TAG = "\">\r\n";
    public static final String XLS_XML_VERSION = "<?xml version=\"1.0\"?>\r\n";
    public static final String XLS_STYLE_SHEET_VERSION = "<xsl:stylesheet version=\"1.0\"\r\n";
    public static final String XLS_NS_TRANSFORM = "xmlns:xsl=\"http://www.w3.org/1999/XSL/Transform\"\r\n";
    public static final String XLS_NS_FORMAT = "xmlns:fo=\"http://www.w3.org/1999/XSL/Format\" >\r\n";
    public static final String XLS_OUTPUT_METHOD_DECLARATION =
        "<xsl:output method=\"text\" omit-xml-declaration=\"yes\" indent=\"no\"/>\r\n";
    public static final String XLS_TEMPLATE_START = "<xsl:template match=\"/\">\r\n";
    public static final String XLS_TEMPLATE_END = "</xsl:template></xsl:stylesheet>";
    public static final String ERR_RETRIEVE_TRANSLATOR_NAMES = "Failed to retrieve translator names. Exception";

    /**
     * Locking Constants
     */
    public static final String UNLOCK = "unlock";

    /**
     * Form Schema Mapping Constants
     */
    public static final String FORM_SCHEMA_MAPPING_FORM_CONFIG_NAME_XPATH = "/mapping/sourceName";
    public static final String FORM_SCHEMA_MAPPING_NAME_XPATH = "/mapping/name";
    public static final String FORM_SCHEMA_MAPPING_SCHEMA_NAME_XPATH = "/formSchemaMapping/schemaName";
    public static final String MAPPING_TYPE_FORM_TO_BARCODE = "form-barcode";

    /**
     * Schema Form Mapping Constants
     */
    public static final String SCHEMA_FORM_SOURCE_XPATH = "/mapping/sourceName";
    public static final String SCHEMA_FORM_MAPPING_NAME_XPATH = "/mapping/name";
    public static final String SCHEMA_FORM_TARGET_XPATH = "/mapping/targetName";
    public static final String MAPPING_TYPE = "/mapping/type";
    public static final String MAPPING_TYPE_SCHEMA_FORM = "schema-form";

    /**
     * API Action Constants
     */
    public static final String API_DEFINITION_NAME = "apiDefinitionName";
    public static final String FORM_API_MAPPING_NAME = "formApiMappingName";

    /**
     * Compute Action Constants
     */
    public static final String COMPUTE_NAME = "computeName";

    /**
     * Restriction Action Constants
     */
    public static final String RESTRICTION_NAME = "restrictionName";
    public static final String PRIMARY_RESTRICTION_NAME = "primaryRestrictionName";
    public static final String DEPEND_ON = "dependOn";

    /**
     * Base Function Action Constants
     */
    public static final String BASE_FUNCTION_PARAM_SET_NAME = "paramSetName";
    public static final String STATUS_WITH_COLON = "Status: ";
    public static final String MAXIMUM_LENGTH_OF_SEQUENCE_NUMBER_REACHED = "Maximum Length of Sequence Number Reached";

    /**
     * Sub-Form Action Constants
     */
    public static final String SUB_FORM_OBJECT = "subFormObject";
    public static final String SUB_FORM_OBJECT_URI = "subFormObjectUri";

    /**
     * Workflow Action Constants
     */
    public static final String WORKFLOW_LIST = "workflowList";
    public static final String WORKFLOW_NAME = "workflowName";
    public static final String JMSX_GROUP_ID = "JMSXGroupID";
    public static final String SEQUENCE_GROUP_ELEMENT = "sequenceGroupElement";
    public static final String UPDATE_WORKFLOW_SUCCESS_MESSAGE = "Successfully updated workflow";
    public static final String UPDATE_WORKFLOW_FAILURE_MESSAGE = "Failed to update workflow";
    public static final String SKIP_WORKFLOW_EXECUTION = "skipWorkflowExecution";
    public static final String CURRENT_NODE_NAME = "currentNodeName";
    public static final String NODE_NAME_REGEX = "(?= ?[^\\w\\s])";
    public static final String WORKFLOW_VARIABLES = "WorkflowVariables";

    /**
     * SSL Certificate Constants
     */
    public static final String ADD_COMPANY = "addCompany";
    public static final String UPLOAD_CERTIFICATE = "uploadCertificate";
    public static final String DELETE_CERTIFICATE = "deleteCertificate";
    public static final String KEY_STORE_PASS_WORD = "keyStorePassword";
    public static final String ALIAS_NAME = "aliasName";
    public static final String STATUS = "status";
    public static final String ACTIVE = "Active";
    public static final String EXPIRED = "Expired";
    public static final String KEYSTORE_EXTENSION = ".keystore";
    public static final String X509_CERTIFICATE = "X.509";
    public static final String HTTPS = "https";
    public static final String SSL_AUTHENTICATION_TYPE_TWO_WAY = "twoWayAuthentication";
    public static final String SSL_AUTHENTICATION_TYPE_ONE_WAY = "oneWayAuthentication";
    public static final String SSL_AUTHENTICATION_TYPE_NONE = "none";
    public static final String PRIVATE_KEY = "PrivateKey";
    public static final String BOUNCY_CASTLE_PROVIDER = "BC";
    public static final String QUERY_PARAM_USE_SSL = "?useSSL=";
    public static final String QUERY_PARAM_TRUST_CERTIFICATE_KEYSTORE_URL = "&trustCertificateKeyStoreUrl=file:";
    public static final String QUERY_PARAM_CLIENT_CERTIFICATE_KEYSTORE_URL = "&clientCertificateKeyStoreUrl=file:";
    public static final String QUERY_PARAM_TRUST_CERTIFICATE_KEYSTORE_PASS_WORD = "&trustCertificateKeyStorePassword=";
    public static final String QUERY_PARAM_CLIENT_CERTIFICATE_KEYSTORE_PASS_WORD =
        "&clientCertificateKeyStorePassword=";
    public static final String SSL_CERTIFICATE_PARSING_FAILED = "SSLCertificate Parsing Failed, Exception";
    public static final String FAILED_TO_CREATE_KEYSTORE_FOR_COMPANY_CODE =
        "Failed to Create KeyStore for Company Code {}";
    public static final String FAILED_TO_GET_VALUES_FOR_COLUMNS = "Failed to get values for columns, Exception";

    /**
     * Cross Schema Linkage constants
     */
    public static final String CROSS_SCHEMA_LINKAGE_PREFIX = "/ucbos/crossschemalinkage/";
    public static final String CROSS_SCHEMA_LINKAGE_SCHEMA_NAME1_XPATH = "/crossschemalinkage/schemaName1";
    public static final String CROSS_SCHEMA_LINKAGE_SCHEMA_NAME2_XPATH = "/crossschemalinkage/schemaName2";
    public static final String CROSS_SCHEMA_LINKAGE_COLLECTION = "crossschemalinkage";

    /**
     * Dynamic Query Constant
     */
    public static final String QUERY_QUERY_NAME = "Dynamic Query Name";
    public static final String DYNAMIC_QUERY = "dynamicquery";
    public static final String QUERY_INPUT = "Query Input";
    public static final String RESULT_TAG = "<result>";
    public static final String RESULT_TAG_CLOSE = "</result>";
    public static final String DYNAMIC_QUERY_NAME_XPATH = "/dynamicquery/queryConfigName";
    public static final String DYNAMIC_QUERY_COMPOSED_QUERY_XPATH = "/dynamicquery/composedQueryType";
    public static final String DYNAMIC_QUERY_QUERY_XPATH = "/dynamicquery/queryType";
    public static final String DYNAMIC_QUERY_NAME_CONSTANT = "dynamicQueryName";
    public static final String DYNAMIC_QUERY_CONSTANT = "dynamicquery";
    public static final String DYNAMIC_QUERY_CAMEL_CASE_CONSTANT = "dynamicQuery";
    public static final String DYNAMIC_QUERY_PRE_BUILT_CONSTANT = "pre-built";
    public static final String DYNAMIC_QUERY_COMPOSED_CONSTANT = "composed";
    public static final String DYNAMIC_QUERY_FIELD_QUERY_CONSTANT = "fieldquery";
    public static final String DYNAMIC_QUERY_DAILY_GROUPING = "daily";
    public static final String DYNAMIC_QUERY_WEEKLY_GROUPING = "weekly";
    public static final String DYNAMIC_QUERY_MONTHLY_GROUPING = "monthly";
    public static final String DYNAMIC_QUERY_YEARLY_GROUPING = "yearly";

    public static final String DYNAMIC_QUERY_HOURLY_GROUPING = "hourly";
    public static final String DYNAMIC_QUERY_MINUTELY_GROUPING = "minutely";
    public static final String DYNAMIC_QUERY_DURATION_GROUPING = "_duration_grouping";
    public static final String DYNAMIC_QUERY_ITERATOR = "iterator";
    public static final String DYNAMIC_QUERY_LIST = "dynamicQueryList";
    public static final String COMPANY_UPDATE_LIST = "companyUpdateList";
    public static final String UPDATE_DYNAMIC_QUERY_SUCCESS_MESSAGE = "Successfully updated Dynamic Query";
    public static final String UPDATE_DYNAMIC_QUERY_FAILURE_MESSAGE = "Failed to update Dynamic Query";
    public static final String DYNAMIC_QUERY_INPUT_VARIABLES = "/dynamicquery/inputVariables/inputVariable";
    public static final String DYNAMIC_FETCH_FAILED = "Failed to perform Dynamic Fetch";
    public static final String FROM_COLLECTION = "fromCollection";
    public static final String TO_COLLECTION = "toCollection";
    public static final String INVALID_DATA_TYPE_FAILED_TO_BUILD_WHERE_CONDITION_QUERY =
        "Invalid data type {}, failed to build where condition query.";
    public static final String INVALID_CONDITION_DESC_FAILED_TO_BUILD_WHERE_CONDITION_QUERY =
        "Invalid condition desc {}, failed to build where condition query.";
    public static final String FOR_TRUNCATE_TYPE = " for truncate type";
    public static final String VALIDATED_VARIABLE = "$validated/";
    public static final String ITERATOR_VARIABLE = "$iterator/";
    public static final String INVALID_CONFIG_FOUND = "Invalid config found";
    public static final String RESULT_OF_QUERY = "Result of Query {} is {} ";
    public static final String FAILED_TO_UPDATE_DYNAMIC_QUERY_EXCEPTION = "Failed to Update Dynamic Query, Exception";
    public static final String UNDERSCORE = "_";
    public static final String SPLIT_BY_COLON = ":";
    public static final String STRATEGY_SCHEMA = "strategyschema";
    public static final String STRATEGY_DOCUMENT_URI = "strategydocumenturi";
    public static final String DATA_TREATMENT_NAME = "datatreatmentname";
    public static final String SLASH_TEXT = "/text()";
    public static final String DATALOADER = "dataloader";
    public static final String DATA_LOADER = "Data Loader";
    public static final String DYNAMIC_QUERY_IS_BEING_USED_IN = "Dynamic Query is being used in {}";

    /**
     * Sequence Generator Constants
     */
    public static final String SEQUENCE_GENERATOR_PREFIX = "/ucbos/sequencegenerator/";
    public static final String SEQUENCE_LENGTH_XPATH = "/sequenceGenerator/sequenceLength";
    public static final String SEQUENCE_VALID_XPATH = "/sequenceGenerator/valid";

    /**
     * Calendar Service Constant
     */
    public static final String RETRIEVE_SCHEMA_OBJECTS = "retrieveSchemaObjects";
    public static final String SOURCE_SCHEMA = "sourceSchema";
    public static final String TARGET_SCHEMA = "targetSchema";
    public static final String FILTER_SCHEMA_NAME = "filterSchemaName";
    public static final String OWNER_DETAIL_USER_NAME = "userName";
    public static final String USER_GROUP_NAME = "userGroupName";
    public static final String RETRIEVE_ALL_OBJECT = "retrieveAllObject";
    public static final String OWNER_FILTER_DETAILS = "ownerDetailFilter";
    public static final String FILTER_APPLIED = "filterApplied";
    public static final String SOURCE_OBJECT_URI = "sourceObjectUri";
    public static final String TARGET_OBJECT_URI = "targetObjectUri";
    public static final String SOURCE_SCHEMA_NAMES = "Source Schema Name";
    public static final String TARGET_SCHEMA_NAME_AND_SCHEMA_MAPPING_NAME =
        "Target Schema Name And Schema Mapping Name";

    /**
     * Camel File splitter constants
     */
    public static final String CAMEL_XML_SPLITTER_STAR = "*";
    public static final String CAMEL_JSON_PATH_SPLITTER = "$.";
    public static final String CAMEL_JSON_PATH = "jsonPath";
    public static final String CAMEL_XLS_HEADER_ROW = "xlsHeaderRow";
    public static final String CAMEL_JSON_SPLITTER = "\\.";
    public static final String CAMEL_SQS_COMPONENT = "aws-sqs";
    public static final String CAMEL_RABBITMQ_COMPONENT = "rabbitmq";
    public static final String CAMEL_ACTIVEMQ_COMPONENT = "activemq";
    public static final String CAMEL_AMAZON_MQ_COMPONENT = "amazonmq";

    /**
     * Scheduling Service Constants
     */
    public static final String SCHEDULING_FACILITY_ID = "Scheduling Facility Id";
    public static final String SUGGESTED_START_DTM = "Suggested Start Date Time";
    public static final String CALCULATED_END_DTM = "Calculated End Date Time";
    public static final String SCHEDULING_DURATION = "Scheduling Duration";
    public static final String SCHEDULING_TYPE = "Scheduling Type";
    public static final String SCHEDULING_EQUIPMENT_TYPE = "Scheduling Equipment Type";
    public static final String SCHEDULING_PRODUCT_CLASS = "Scheduling Product Class";
    public static final String SCHEDULING_CARRIER_CODE = "Scheduling Carrier Code";
    public static final String SCHEDULING_DOCK_TYPE = "Scheduling Dock Type";
    public static final String SCHEDULING_DOCK_DOOR = "Scheduling Dock Door";
    public static final String SCHEDULED_START_DTM = "Scheduled Start Date Time";
    public static final String DAY_OF_WEEK = "Day of Week";
    public static final String START_DATE = "startDate";
    public static final String END_DATE = "endDate";
    public static final String FACILITY_ID = "facilityId";
    public static final String DAYOF_WEEK = "dayOfWeek";
    public static final String DOCK_TYPE = "dockType";
    public static final String DOCK_DOOR_ID = "dockDoorId";
    public static final String FACILITY_OPERATING_HOURS = "facilityOperatingHours";
    public static final String DOCK_OPERATING_HOURS = "dockOperatingHours";

    public static final String SCHEDULING_STATUS_CONFIRMED = "Confirmed";
    public static final String DYNAMIC_QUERY_RESULT_PREFIX = "/result/object";
    public static final String DYNAMIC_QUERY_PRE_BUILT_TYPE_RESULT_PREFIX = "/result/Details";
    public static final String IS_START_DATE_TIME_UPDATED = "isStartDateTimeUpdated";
    public static final String FALSE_CONSTANT = "false";
    public static final String TRUE_CONSTANT = "true";
    public static final String DYNAMIC_QUERY_RESULT_OBJECT_ELEMENT_NAME = "object";
    public static final String DOCK_DOOR_ID_ELEMENT = "/result/object/DockDoorID";
    public static final String START_TIME_ELEMENT = "/result/object/DockStartTime";
    public static final String END_TIME_ELEMENT = "/result/object/DockEndTime";
    public static final String DATE_TIME_FORMAT_WITH_OFFSET = "yyyy-MM-dd'T'HH:mm:ss.SSSXXXXX";
    public static final String TIME_ZONE = "Time Zone";
    public static final String DOT = ".";
    public static final String ZERO_TIMEZONE = "z";

    /**
     * API CONSTANTS
     */
    public static final String API_MEDIA_TYPE_FORM_ENCODED = "application/x-www-form-urlencoded";
    public static final String PAGINATION_BY_RECORD_INDEX = "byrecordindex";
    public static final String PAGINATION_BY_PAGE_INDEX = "bypageindex";
    public static final String PAGINATION_BY_URL = "byurl";
    public static final String CUSTOM = "Custom";
    public static final String FAILED_TO_PROCESS_API_REQUEST = "Failed to process api request";
    public static final String FAILED_TO_POPULATE_REQUEST_PARAM_FROM_API
        = "Failed to populate request params from api mapping";
    public static final String AUTHORIZATION = "Authorization";
    public static final String AUTHORIZATION_HEADER_KEY = "authorization";
    public static final String FAILED_TO_RETRIEVE_BEARER_TOKEN = "Failed to Retrieve Bearer Token for {}";
    public static final String FAILED_TO_UPDATE_XPATH_VALUE_IN_DOCUMENT = "Failed to update XPath value in document";
    public static final String GRANT_TYPE = "grant_type";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String ACCEPT = "Accept";
    public static final String UPDATED_REQUEST_BODY = "Updated Request Body String is : {}";
    public static final String REQUEST_PARAM = "Request Param";
    public static final String PATH_VARIABLE = "Path Variable";
    public static final String REQUEST_BODY = "Request Body";
    public static final String X_AUTHORIZATION = "X-Authorization";
    public static final String RESPONSE_TYPE_REQUEST_ELEMENT = "Request Element";
    public static final String RESPONSE_TYPE_SCHEMA_ELEMENT = "Schema Element";
    public static final String IGNORE_KEY = "ignoreKey";
    public static final String SEND_AS_NULL = "sendAsNull";
    public static final String AUTH_HEADER_BEARER = "Bearer ";

    /**
     * Transaction Data Upload CONSTANTS
     */
    public static final String INBOUND_UPLOAD = "inboundUpload";
    public static final String FILE_CONTENT = "fileContent";
    public static final String XPATH_DATATYPE_MAP = "xPathDataTypeMap";
    public static final String FAILED_TO_TRANSFORM_XML = "Failed to Transform XML";

    /**
     * HTTP Headers Constants
     */
    public static final String HTTP_METHOD_POST = "POST";
    public static final String HTTP_METHOD_GET = "GET";
    public static final String HTTP_METHOD_DELETE = "DELETE";

    /**
     * SOAP Definition Constants
     */
    public static final String SOAP_DEFINITION = "soapdefinition";
    public static final String SOAP_DEFINITION_PREFIX = "/ucbos/soapdefinition/";
    public static final String WSDL_PREFIX = "/ucbos/soapdefinition/wsdl/";
    public static final String REQUEST_MESSAGE_PREFIX = "/ucbos/soapdefinition/requestmessage/";
    public static final String[] SOAP_DEFINITION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, SOAP_DEFINITION};
    public static final String[] WSDL_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "wsdl"};
    public static final String[] REQUEST_MESSAGE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "requestmessage"};
    public static final String WSDL_TYPE_FILE = "file";
    public static final String SOAP_DEFINITION_NAME = "soapDefinitionName";
    public static final String SOAP_DEFINITION_TYPE = "soapDefinitionType";
    public static final String SOAP_REQUEST_MESSAGE = "soapRequestMessage";
    public static final String SOAP_ACTION = "SOAPAction";

    /**
     * Filter condition Constants
     */
    public static final String FILTER_CONDITION_ENDS_WITH = "Ends with";
    public static final String FILTER_CONDITION_NOT_EQUAL_TO = "Not equal to";
    public static final String FILTER_CONDITION_GREATER_THAN = "Greater than";
    public static final String FILTER_CONDITION_LESSER_THAN = "Less than";
    public static final String FILTER_CONDITION_GREATER_THAN_OR_EQUAL_TO = "Greater than or equal to";
    public static final String FILTER_CONDITION_LESSER_THAN_OR_EQUAL_TO = "Less than or equal to";
    public static final String FILTER_CONDITION_STARTS_WITH = "Starts with";
    public static final String FILTER_CONDITION_EQUALS_TO = "Equals to";
    public static final String FILTER_CONDITION_CONTAINS = "Contains";
    public static final String FILTER_CONDITION_IN = "In";
    public static final String FILTER_CONDITION_OR = "$_or_$";
    public static final String FILTER_CONDITION_AND = "$_and_$";

    /**
     * Printer and Report Constants
     */
    public static final String PRINTER_PROFILE_PREFIX = "/ucbos/printerprofile/";
    public static final String[] PRINTER_PROFILE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.PRINTER_PROFILE};
    public static final String REPORT_PROFILE_PREFIX = "/ucbos/reportprofile/";
    public static final String[] REPORT_PROFILE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "reportProfile"};
    public static final String PRINTER_REPORT_GROUP_PREFIX = "/ucbos/printerreportgroup/";
    public static final String REPORT_TYPE_PATH = "/reportProfile/reportType";
    public static final String REPORT_PROFILE_NAME_XPATH = "/reportProfile/reportProfileName";
    public static final String PRINTER_PROFILE_NAME_XPATH = "/printerProfile/printerProfileName";
    public static final String PRINTER_TYPE_PATH = "/printerProfile/printerType";
    public static final String ELEMENT_PRINTER_REPORT_GROUP_ID = "printerReportGroupId";
    public static final String PRG_ID_XPATH = "/printerReportGroup/printerReportGroupId";
    public static final String USER_NAME_XPATH = "/printerReportGroup/userName";
    public static final String PRG_REPORT_PROFILE_NAME_XPATH = "/printerReportGroup/reportProfileName";
    public static final String PRG_PRINTER_PROFILE_NAME_XPATH = "/printerReportGroup/printerProfileName";
    public static final String REPORT_SOURCE_AS_SCHEMA = "Schema";
    public static final String REPORT_SOURCE_AS_QUERY = "query";
    public static final String OPEN_BRACES = "{{";
    public static final String CLOSE_BRACES = "}}";
    public static final String SPACE_DELIMITER = "_:SPACE:_";
    public static final String HTTP_PROXY_HOST_CUSTOM = "http.proxyHost.custom";
    public static final String HTTP_PROXY_PORT_CUSTOM = "http.proxyPort.custom";
    public static final String ZPL_FILE = "file";
    public static final String ZPL_REQUEST_HEADER = "Accept";
    public static final String ZPL_SIZE = "8dpmm/labels/4x6/0/";
    public static final String PDF_CONTENT_TYPE = "application/pdf";
    public static final String REPORT = "report";
    public static final String XPATH_VALUE_ZERO = "0";
    public static final String PRG_TYPE_XPATH = "/printerReportGroup/type";
    public static final String PRG_ASSIGNED = "assigned";
    public static final String PRG_PREFERRED = "preferred";
    public static final String PRG_HARDCODED = "hardcoded";

    /**
     * Regular Expression Constants
     */
    public static final String NUMERIC_WITH_DECIMAL_REGEX = "^[0-9]+(\\.([0-9]{1,2})?)?$"; // Ex: 01.53, 123.44
    public static final String PERCENTAGE_REGEX = "^((100)|(\\d{0,2}))$"; // Ex: 0 to 100 (Range Values)
    public static final String INTEGER_REGEX = "^(-?\\d{1,9}|-?1\\d{9}|-?20\\d{8}|-?21[0-3]\\d{7}|-?214[0-6]\\d{6}|"
        + "-?2147[0-3]\\d{5}|-?21474[0-7]\\d{4}|-?214748[012]\\d{4}|-?2147483[0-5]\\d{3}|-?21474836[0-3]\\d{2}|"
        + "214748364[0-7]|-214748364[0-8])$";
    // Ex: -2147483648 to 2147483647 (Range Values)
    public static final String DATE_REGEX = "\\d{2}-\\w{3}-\\d{4}"; // Ex: 02-Jan-2021, 15-aug-2021
    public static final String TIME_REGEX = "^([0-1]\\d|2[0-3]):([0-5]\\d):([0-5]\\d)$"; // Ex: 10:20:50, 23:59:59
    public static final String LATITUDE_REGEX = // Ex: -90 to 90 (Range Values)
        "^(\\+|-)?(?:90(?:(?:\\.0{1,6})?)|(?:[0-9]|[1-8][0-9])(?:(?:\\.[0-9]{1,6})?))$";
    public static final String LONGITUDE_REGEX = // Ex: -180 to 180 (Range Values)
        "^(\\+|-)?(?:180(?:(?:\\.0{1,6})?)|(?:[0-9]|[1-9][0-9]|1[0-7][0-9])(?:(?:\\.[0-9]{1,6})?))$";
    public static final String STRING_REGEX = "^[a-zA-Z0-9]+([\\w _]*[a-zA-Z0-9]+)*$"; // Ex: Abc, ABC, abc, Ab123
    public static final String STRING_WITH_SPACE_REGEX = "^[a-zA-Z]+([\\w _]*[a-zA-Z]+)*$"; // Ex: Team UCBOS,
    public static final String HYPERLINK_REGEX = "^(http|https)://(.*)"; // Ex: https://www.ucbos.com
    public static final String CURRENCY_REGEX = // Ex: 1000.23 USD, 2050 USD
        "((0\\.((0[1-9]{1})|([1-9]{1}([0-9]{1})?)))|(([1-9]+[0-9]*)(\\.([0-9]{1,2}))?))\\s{1}[a-zA-Z]{3}";
    public static final String EMAIL_REGEX = // Ex: inquiries@ucbos.com
        "^\\w+([\\.!#\\$%&\\'\\*\\+-=\\?\\^`\\{\\|\"\\(\\),:;<>\\[\\]]?\\w+)*@\\w+([\\.-]?\\\\w+)*(\\.\\w{2,3})+$";
    public static final String BOOLEAN_REGEX = "^(true|false|TRUE|FALSE)$"; // Ex: TRUE, true, FALSE, false
    public static final String SPACE_REMOVE_REGEX = "[ ]{2,}"; // Ex: [ ], [ ]
    public static final String REPLACE_SQUARE_BRACKETS_REGEX = "(^\\[|\\,|\\]$)"; // Ex: [], ,]
    public static final String NAMESPACE_ATTRIBUTE_REGEX = "xmlns.*?(\"|\').*?(\"|\')"; // Ex: xmlns:ns=http://www....
    public static final String XSI_ATTRIBUTE_REGEX = "xsi.*?(\"|\').*?(\"|\')"; // Ex: xsi:ns, xsi:typ
    public static final String OPENING_TAG_PREFIX_REGEX = "(<)(\\w+:)(.*?>)"; // Ex: <ns:Name>, <typ:Address>
    public static final String CLOSING_TAG_PREFIX_REGEX = "(</)(\\w+:)(.*?>)"; // Ex: </ns:Name>, </typ:Address>
    public static final String PRINT_NO_OF_COPIES_PATTERN = "^[0-9]*$";
    public static final String FILTER_DATE_REGEX = "^(-?(?:[1-9][0-9]*)?[0-9]{4})-(1[0-2]|0[1-9])-"
        + "(3[01]|0[1-9]|[12][0-9])T(2[0-3]|[01][0-9]):([0-5][0-9]):([0-5][0-9])(\\.[0-9]{3,4})?(Z)?$";
    public static final String BOUNDARY_REGEX = "\\b";
    public static final String EVALUATE_AND_UPDATE_EXPRESSIONS_REGEX = "[A-Za-z0-9]+(?:[ _][A-Za-z0-9]+)*"
        + "(?=\\s+(?:and|or|duration|is null|is not null)\\b|\\s*(?:=|!=|>=|<=|>|<|\\+|-|\\*|/)|\\s|\\)|$)";

    /**
     * UNUF Constants
     */
    public static final String FUNCTION_DETAIL_TYPE = "function";
    public static final String OPERATION_SUM = "add";
    public static final String OPERATION_TYPE_COPY = "copy";

    /**
     * Status Message Constants
     **/
    public static final String CREATED_DATA_SUCCESSFULLY = "Created the data Successfully";
    public static final String COPIED_DATA_SUCCESSFULLY = "Copied the data Successfully";
    public static final String EDITED_DATA_SUCCESSFULLY = "Edited the data Successfully";
    public static final String EXPORTED_DATA_SUCCESSFULLY = "Data Exported Successfully";
    public static final String DELETED_DATA_SUCCESSFULLY = "Deleted the data Successfully";

    /**
     * Predict Audit Details constants
     */
    public static final String CREATED_SOURCE_TYPE = "createdSourceType";
    public static final String CREATED_SOURCE = "createdSource";
    public static final String CREATED_DATE_TIME = "createdDttm";
    public static final String MODIFIED_SOURCE_TYPE = "modifiedSourceType";
    public static final String MODIFIED_SOURCE = "modifiedSource";

    public static final String LAST_MODIFIED_DATETIME = "modifiedDateTime";
    public static final String MODIFIED_DATE_TIME = "modifiedDttm";

    /**
     * Document Report Constants
     */
    public static final String DOCUMENT_REPORT_PREFIX = "/ucbos/documentreport/";
    public static final String REPORT_TYPE_DOCUMENT = "document";
    public static final String REPORT_FORMAT_ATTRIBUTE_NAME = "Report Format";
    public static final String EMAIL_TEMPLATE_NAME = "Email Template Name";
    public static final String DOC_URI = "docUri";
    public static final String[] JASPER_REPORT_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "jasperreport"};
    public static final String NUMBER_OF_COPIES = "numberOfCopies";
    public static final String XPATH_FOR_NUMBER_OF_COPIES = "Xpath for No Of Copies";
    public static final String DEFAULT_NO_OF_COPIES = "Default Number Of Copies";
    public static final String PDF_FILE_EXTENSION = "pdf";
    public static final String CSV_FILE_EXTENSION = "csv";
    public static final String XLS_FILE_EXTENSION = "xls";
    public static final String HTML_FILE_EXTENSION = "html";
    public static final String DOC_URI_SEPARATOR = "/";
    public static final String DOCUMENT_ROOT_NODE_NAME = "dxml";

    /**
     * Template based report constants
     */
    public static final String REPORT_TYPE_TEMPLATE_BASED = "templatebased";
    public static final String TEMPLATE_POPULATION_ROW_WISE = "rowwise";
    public static final String ROOT_ELEMENT_START_TAG = "<tXML>";
    public static final String ROOT_ELEMENT_END_TAG = "</tXML>";
    public static final String DYNAMIC_QUERY_RESULT_OBJECT_XPATH = "/tXML/result/object";
    public static final String TEMPLATE_REPORT_URI_PREFIX = "/ucbos/reportprofile/templatereport/";
    public static final String TEMPLATE_REPORT_COLLECTION = "templateBasedReport";
    public static final String ROOT_ELEMENT_TAG_NAME = "tXML";
    public static final int TOTAL_ALPHABETS_COUNT = 26;

    /**
     * Generation Type Constants for Document Report
     */
    public static final String GENERATION_TYPE = "Generation Type";
    public static final String GENERATION_TYPE_PRINT = "print";
    public static final String GENERATION_TYPE_DOWNLOAD = "download";
    public static final String GENERATION_TYPE_EMAIL = "email";

    /**
     * Constants for Download Generation type
     */
    public static final String REPORT_CONTENT = "reportContent";
    public static final String REPORT_DOWNLOAD = "download";
    public static final String REPORT_FORMAT = "reportFormat";
    public static final String REPORT_NAME = "reportName";

    /**
     * JasperReport Encoding Constant
     */
    public static final String JASPER_REPORT_ENCODING = "UTF-8";

    /**
     * JasperReport Variable Constants
     */
    public static final String VARIABLE_EXPRESSION_PREFIX = "$V{";
    public static final String VARIABLE_EXPRESSION_SUFFIX = "}";
    public static final String COLUMN_FOOTER_VARIABLE = "ColumnFooterVariable";
    public static final String TABLE_FOOTER_VARIABLE = "TableFooterVariable";

    /**
     * JasperReport Text Field Expression Constants
     */
    public static final String TEXT_FIELD_EXPRESSION_PREFIX = "$F{";
    public static final String TEXT_FIELD_EXPRESSION_SUFFIX = "}";

    /**
     * JasperReport Page Constants
     */
    public static final String LANDSCAPE = "landscape";

    /**
     * JasperReport Band Constants
     */
    public static final String TITLE_BAND = "title";
    public static final String PAGE_HEADER = "pageHeader";
    public static final String DETAIL_BAND = "detail";
    public static final String PAGE_FOOTER = "pageFooter";
    public static final String SUMMARY = "summary";

    /**
     * JasperReport Image Element Constants
     */
    public static final String CLIP = "clip";
    public static final String FILL_FRAME = "fillFrame";
    public static final String RETAIN_SHAPE = "retainShape";

    /**
     * Horizontal Alignment Constants for JasperReport Element
     */
    public static final String LEFT = "left";
    public static final String CENTER = "center";
    public static final String RIGHT = "right";
    public static final String JUSTIFIED = "justified";

    /**
     * Vertical Alignment Constants for JasperReport Element
     */
    public static final String TOP = "Top";
    public static final String MIDDLE = "Middle";
    public static final String BOTTOM = "Bottom";

    /**
     * Rotation Constants for JasperReport Element
     */
    public static final String NONE = "none";
    public static final String LEFT_ROTATION = "leftRotation";
    public static final String RIGHT_ROTATION = "rightRotation";
    public static final String UPSIDE_DOWN = "upsideDown";

    /**
     * Calculation Constants for JasperReport
     */
    public static final String SUM = "Sum";
    public static final String AVERAGE = "Average";
    public static final String COUNT = "Count";
    public static final String HIGHEST = "Highest";
    public static final String LOWEST = "Lowest";

    /**
     * Composite Element Type Constants
     */
    public static final String DATE = "Date";
    public static final String TIME = "Time";

    /**
     * Line Style Constants
     */
    public static final String DASHED = "Dashed";
    public static final String SOLID = "Solid";
    public static final String DOTTED = "Dotted";
    public static final String DOUBLE = "Double";

    /**
     * Direction Constants for JasperReport Element
     */
    public static final String TOP_DOWN = "TopDown";
    public static final String BOTTOM_UP = "BottomUp";

    /**
     * Barcode Type Constants
     */
    public static final String QRCODE = "QRCode";
    public static final String INT2OF5 = "Int2of5";
    public static final String POST_NET = "PostNet";
    public static final String PDF417 = "PDF417";
    public static final String CODABAR = "Codabar";
    public static final String CODE128 = "Code128";
    public static final String EAN128 = "EAN128";
    public static final String EAN13 = "EAN13";
    public static final String EAN8 = "EAN8";
    public static final String USPS = "USPS";
    public static final String ROYAL_MAIL_CUSTOMER = "RoyalMailCustomer";
    public static final String DATAMATRIX = "DataMatrix";
    public static final String CODE39 = "Code39";
    public static final String UPCA = "UPCA";
    public static final String UPCE = "UPCE";

    /**
     * EvaluationTime Constants for Composite Elements
     */
    public static final String EVALUATION_TIME_NOW = "Now";
    public static final String EVALUATION_TIME_REPORT = "Report";
    public static final String EVALUATION_TIME_PAGE = "Page";

    /**
     * File Extension Constants for Report Export
     */
    public static final String PDF = "PDF";
    public static final String XLS = "XLS";
    public static final String CSV = "CSV";
    public static final String HTML = "HTML";

    /**
     * XLS JasperReport Property Constants
     */
    public static final String XLS_EXCLUDE_ORIGIN_KEEP_FIRST_BAND_PAGE_HEADER =
        "net.sf.jasperreports.export.xls.exclude.origin.keep.first.band.1";
    public static final String XLS_EXCLUDE_ORIGIN_BAND_PAGE_FOOTER =
        "net.sf.jasperreports.export.xls.exclude.origin.band.2";
    public static final String XLS_AUTO_FIT_ROW = "net.sf.jasperreports.export.xls.auto.fit.row";
    public static final String XLS_AUTO_FIT_COLUMN = "net.sf.jasperreports.export.xls.auto.fit.column";
    public static final String XLS_AUTO_FIT_TRUE = "true";

    /**
     * CSV JasperReport Property Constants
     */
    public static final String CSV_EXCLUDE_ORIGIN_KEEP_FIRST_BAND_PAGE_HEADER =
        "net.sf.jasperreports.export.csv.exclude.origin.keep.first.band.pageHeader";
    public static final String CSV_EXCLUDE_ORIGIN_BAND_PAGE_FOOTER =
        "net.sf.jasperreports.export.csv.exclude.origin.band.pageFooter";

    /**
     * Report Date Field Expression Constants
     */
    public static final String REPORT_DATE_DATA_TYPE = "java.util.Date";

    /**
     * Smart Analytics Constant
     */
    public static final String SMART_ANALYTICS_PREFIX = "/ucbos/analytics/";
    public static final String COUNT_AGGREGATE = "count";
    public static final String COUNT_DISTINCT_AGGREGATE = "countdistinct";
    public static final String SUM_AGGREGATE = "sum";
    public static final String MIN_AGGREGATE = "min";
    public static final String MAX_AGGREGATE = "max";
    public static final String MEAN_AGGREGATE = "mean";
    public static final String MODE_AGGREGATE = "mode";
    public static final String MEDIAN_AGGREGATE = "median";
    public static final String MEAN_AGGREGATE_VALUE = "avg";
    public static final String FIRST_QUARTILE_AGGREGATE = "firstquartile";
    public static final String THIRD_QUARTILE_AGGREGATE = "thirdquartile";
    public static final String PERCENTILE_95_AGGREGATE = "percentile95";
    public static final String EXECUTE_ALL_STATISTICS = "executeAllStatistics";
    public static final String EXECUTE_STATISTICS = "executeStatistics";
    public static final String EXECUTE_ALL_GROUP_BY = "executeAllGroupBy";
    public static final String EXECUTE_GROUP_BY = "executeGroupBy";
    public static final String EXECUTE_ALL_TIMESLOT = "executeAllTimeSlot";
    public static final String EXECUTE_TIMESLOT = "executeTimeSlot";
    public static final String EXECUTE_PLANNING = "executePlanning";
    public static final String SMART_ANALYTICS_NAME = "smartAnalyticsName";
    public static final String SMART_ANALYTICS_LIST = "smartAnalyticsList";
    public static final String SMART_STATISTICS_NAME = "smartStatisticsName";
    public static final String SMART_TIMESLOT_NAME = "smartTimeslotName";
    public static final String SMART_GROUP_BY_NAME = "smartGroupByName";
    public static final String SMART_GROUP_BY = "smartGroupBy";
    public static final String SMART_STATISTICS = "smartStatistics";
    public static final String ANALYTICS_COLLECTION_QUERY = "_:analytics_collection_query:_";
    public static final String SMART_ANALYTICS_NAME_XPATH = "/smartAnalytics/smartAnalyticsName";
    public static final String SMART_ANALYTICS_SCHEMA_NAME_XPATH = "/smartAnalytics/schemaName";
    public static final String START_DATETIME = "Start_DateTime";
    public static final String END_DATETIME = "End_DateTime";
    public static final String INTERVAL = "Interval";
    public static final int BATCH_SIZE = 100000;
    public static final String AGGREGATION_PATH_QUERY = "aggregatePathQuery";
    public static final String UPDATE_SMART_ANALYTICS_SUCCESS_MESSAGE = "Updated Smart Analytics Successfully";
    public static final String UPDATE_SMART_ANALYTICS_FAILURE_MESSAGE = "Failed to Update Smart Analytics";
    public static final String ANALYTICS_COLLECTION = "analytics";
    public static final String FILTER_CONDITION = "_:filter_condition:_";
    public static final String ANALYTICS_DETAIL = "analyticsDetail";

    public static final String ANALYTICS_LABEL = "label";

    /**
     * XSDBuilder Constants
     */
    public static final String TEMPLATE_SHEET_NAME = "Template";
    public static final String SAMPLE_DATA_SHEET_NAME = "Sample";
    public static final String ROOT_ELEMENT_NAME = "Root Element Name";
    public static final String SCHEMA_IDENTIFIER = "Schema Identifier";
    public static final String PARENT_NAME = "Parent Name";
    public static final String ELEMENT_NAME = "Element Name";
    public static final String DATA_TYPE = "Datatype";
    public static final String MIN_OCCURS = "Min Occurs";
    public static final String MAX_OCCURS = "Max Occurs";
    public static final String MIN_CHAR_LENGTH = "Min Char Length";
    public static final String MAX_CHAR_LENGTH = "Max Char Length";
    public static final String TOTAL_DIGITS = "Total Digits";
    public static final String DIGITS_AFTER_DECIMAL = "Digits After Decimal";
    public static final String NILLABLE = "Nillable";
    public static final int ROOT_ELEMENT_CELL = 0;
    public static final int SCHEMA_IDENTIFIER_CELL = 1;
    public static final int PARENT_NAME_CELL = 2;
    public static final int ELEMENT_NAME_CELL = 3;
    public static final int DATA_TYPE_CELL = 4;
    public static final int MIN_OCCUR_CELL = 5;
    public static final int MAX_OCCUR_CELL = 6;
    public static final int MIN_CHAR_LENGTH_CELL = 7;
    public static final int MAX_CHAR_LENGTH_CELL = 8;
    public static final int TOTAL_DIGITS_CELL = 9;
    public static final int DIGITS_AFTER_DECIMAL_CELL = 10;
    public static final int NULLABLE_CELL = 11;
    public static final String TRUE = "true";
    public static final String DATA_TYPE_CONSTANT = "dataType";
    public static final String MIN_OCCURS_CONSTANT = "minOccurs";
    public static final String MAX_OCCURS_CONSTANT = "maxOccurs";
    public static final String MIN_CHAR_LENGTH_CONSTANT = "minCharLength";
    public static final String MAX_CHAR_LENGTH_CONSTANT = "maxCharLength";
    public static final String TOTAL_DIGITS_CONSTANT = "totalDigits";
    public static final String DIGITS_AFTER_DECIMAL_CONSTANT = "digitsAfterDecimal";
    public static final String NILLABLE_CONSTANT = "nillable";
    public static final String DEFAULT_VALUE_CONSTANT = "defaultValue";
    public static final String DEFAULT_MAX_OCCUR = "1";
    public static final String DEFAULT_MIN_OCCUR_FOR_NULLABLE = "0";
    public static final String DEFAULT_MIN_OCCUR_FOR_NON_NULLABLE = "1";
    public static final String DEFAULT_MIN_LENGTH_FOR_NULLABLE = "0";
    public static final String DEFAULT_MIN_LENGTH_FOR_NON_NULLABLE = "1";
    public static final String BOOLEAN_DATA_TYPE = "BOOLEAN";
    public static final String DEFAULT_INTEGER = "10";
    public static final String DEFAULT_LONG = "19";
    public static final String DEFAULT_DECIMAL = "8";
    public static final String DEFAULT_MAX_LENGTH = "150";
    public static final String STRING_DATA_TYPE = "STRING";
    public static final String DATE_TIME_DATA_TYPE = "DATETIME";
    public static final String DATE_DATA_TYPE = "DATE";
    public static final String TIME_DATA_TYPE = "TIME";
    public static final String DECIMAL_DATA_TYPE = "DECIMAL";
    public static final String INTEGER_DATA_TYPE = "INTEGER";
    public static final String LONG_DATA_TYPE = "LONG";
    public static final String SCHEMA_TYPE = "schemaType";
    public static final String ROOT_ELEMENT_SAMPLE_DATA = "RELE";
    public static final String SCHEMA_SCHEMA_IDENTIFIER_SAMPLE_DATA = "SIDE";
    public static final String PARENT_ONE_SAMPLE_DATA = "/PARE";
    public static final String PARENT_TWO_SAMPLE_DATA = "/PARE/DETAIL";
    public static final String ELEMENT_ONE_SAMPLE_DATA = "ELEM1";
    public static final String ELEMENT_TWO_SAMPLE_DATA = "ELEM2";
    public static final String ELEMENT_SAMPLE_DATA = "ELEM";
    public static final String UPLOADED_FILE_FORMAT = "uploadedFileFormat";
    public static final String ADDING_NEW_LINE = "\">\r\n";
    public static final String COMPLEX_TYPE_OPENING_TAG = "<xs:complexType>\r\n";
    public static final String COMPLEX_TYPE_CLOSING_TAG = "</xs:complexType>";
    public static final String ELEMENT_CLOSING_TAG = "</xs:element>";
    public static final String SEQUENCE_CLOSING_TAG = "</xs:sequence>\r\n";
    public static final String XSD_BASE = "base";
    public static final String XS_DATETIME = "xs:datetime";

    /**
     * Cache XPath
     */
    public static final String XPATH_WIDGET_NAME = "/dashboarddetail/widgets/widget/widgetName";
    public static final String XPATH_WIDGET_TYPE = "/dashboarddetail/widgets/widget/widgetType";
    public static final String XPATH_WIDGET = "/dashboarddetail/widgets/widget";
    public static final String XPATH_WIDGET_UNIQUE_ID = "/dashboarddetail/widgets/widget/uniqueId";
    public static final String PREFIX_URI = "/ucbos/uilayout/home";
    public static final String DELETED_WIDGETS = "deletedWidgets";

    public static final String SELECTED_WIDGETS = "selectedWidgets";
    public static final String DELETED_WIDGET_EMPTY = "{}";
    public static final String UPDATE_ALL_USERS_IN_USER_GROUPS = "updateAllUsersInUserGroups";
    /**
     * Evaluate and update constants
     */
    public static final String EVALUATE_AND_UPDATE_NAME = "evaluateAndUpdateName";
    public static final String EVALUATE_AND_UPDATE_TYPE_XPATH = "/evaluateAndUpdate/type";
    public static final String EVALUATE_AND_UPDATE_FORM_CONFIG_NAME = "/evaluateAndUpdate/formConfigName/text()";
    public static final String EVALUATE_AND_UPDATE_NAME_XPATH = "/evaluateAndUpdate/name";
    public static final String EVALUATE_AND_UPDATE_PARAM_NAME_XPATH = "/evaluateAndUpdate/paramName";
    public static final String EVALUATE_AND_UPDATE_INPUT_VARIABLE_PREFIX = "UI__SPACE__";
    public static final String EVALUATE_AND_UPDATE_EXPRESSION_PREFIX = "Expression__SPACE__";
    public static final String EVALUATE_AND_UPDATE_SUCCESS = "Evaluate and update processed Successfully";
    public static final String LIST_VIEW = "listview";
    public static final String UPDATE_EVALUATE_AND_UPDATE_SUCCESS_MESSAGE =
        "Successfully updated Evaluate And Update Config";
    public static final String UPDATE_EVALUATE_AND_UPDATE_FAILURE_MESSAGE =
        "Failed to update Evaluate And Update Config";
    public static final String DATE_TIME_DATATYPE = "datetime";
    public static final String DOLLAR_DETAIL_WITH_FORWARD_SLASH = "$detail/";
    public static final String DOLLAR_DETAIL = "$detail";
    public static final String RESULT_TO_UPDATE_VARIABLE = " {$resultToUpdate}))\n";
    public static final String DYNAMIC_INPUT_ITR = "$dynamicInputItr";
    public static final String DOCUMENT = "$document";
    public static final String ORDER_BY = " order by ";
    public static final String BRACES_WITH_IF = " := (if(";
    public static final String INDEX_EQ_ZERO_THEN_ELSE = "[1] eq 0) then() else(";
    public static final String INDEX_MINUS_ONE_XDMP_SET = "[2] - 1], xdmp:set(";
    public static final String EU_ACTION = "eu";
    public static final String EU_FN_DOC_URI_CONSTANT = "fn:doc($crossLinkedUri)";
    public static final String EU_RESULT_QUERY = "_RESULT := ";
    public static final String EU_XML_DETAIL = "_XML_detail";
    public static final String EU_RESULT_TO_BE_UPDATED = "let $resultToUpdate := ";
    public static final String EU_TRUE_UPDATE_DETAIL_NOT_FOUND = "fn:error(xs:QName('ERROR'),"
        + " 'True update details not found')";
    public static final String EU_FALSE_UPDATE_DETAIL_NOT_FOUND = "fn:error(xs:QName('ERROR'),"
        + " 'False update details not found')";
    public static final String EU_CURRENT_DATE_TIME = (BaseConstants.NEW_LINE_CHARACTER)
        .concat("fn:format-dateTime(fn:adjust-dateTime-to-timezone(fn:current-dateTime(), ")
        .concat("xs:dayTimeDuration('PT0H')), ")
        .concat("'[Y0001]-[M01]-[D01]T[H01]:[m01]:[s01].[f001]Z')");
    public static final String EU_MODIFIED_SOURCE_TYPE = "$modifiedSourceType";
    public static final String EU_MODIFIED_SOURCE = "$modifiedSource";
    public static final String EU_DETAIL_CONSTANT = "$detail/";
    public static final String EU_EXPRESSION_FOR_NULL_AND_NOT_NULL_PREFIX = "(?<!\\w)\\(";
    public static final String EU_EXPRESSION_FOR_NULL_AND_NOT_NULL_SUFFIX = "\\)(?!\\s*[+\\-*/%<>=!&|^])";
    public static final String LET_DOLLAR = "let $";
    public static final String OBJECT_TYPE_UI = "ui";
    public static final String OBJECT_TYPE_DQ = "dq";

    /**
     * Cache constants
     */
    public static final String CACHE_CLEARED_SUCCESSFULLY_FOR_COMPANY =
        "Cache cleared successfully for map %s in company %s";
    public static final String CACHE_CLEARED_SUCCESSFULLY_FOR_SERVICE_NAME =
        "Cache cleared successfully for map %s in company %s for service name %s";
    public static final String NO_CACHE_FOUND_FOR_KEY = "No cache entry found for key %s";
    public static final String CACHE_CLEARED_SUCCESSFULLY_FOR_KEY = "Cache cleared successfully for key %s";
    public static final String NO_CACHE_ENTRY_EXIST_FOR_KEY = "No cache entry exists for the keys %s";
    public static final String WIDGETS_CACHE = "widgets";
    public static final String APPDATA_CACHE = "appdata";
    public static final String SERVICES_CACHE = "services";
    public static final String CACHE_SERVICE_ANALYTICS = "analytics";
    public static final String CACHED_ON_STARTUP = "startupCacheStatus";
    public static final String CACHED_ENTITY_INSTANCE = "entityInstance";
    public static final String CACHED_MERGE_XSLT = "mergeXslt";
    public static final String CACHED_XSLT = "xslt";
    public static final String CA_SCHEMA_VIEW = "schemaView";
    public static final String WORK_FLOW = "workflow";
    public static final String CACHE_KEY = "cacheKey";
    public static final String REDIS_ENCRYPTION_KEY = "Redis_Encryption_Key";
    public static final String REDIS_USERNAME = "Redis_Username";
    public static final String REDIS_PASSWORD = "Redis_Password";
    public static final String APPDATA = "appdata";
    public static final String USER  = "user";
    public static final String USER_MODULE = "usermodules";
    public static final String SSL_CERTIFICATE = "sslCertificate";
    public static final String CACHED_COMPANY_METADATA = "companyMetadata";
    public static final String CROSS_SCHEMA_LINKAGE = "crossSchemaLinkage";
    public static final String ENTITY = "entity";
    public static final String CACHE_EXTERNAL_API_AUTHENTICATION = "externalAPIAuthentication";
    public static final String COMPOSITION_RECASTER = "compositionRecaster";
    public static final String CA_RULE_SET = "ruleSet";
    public static final String CA_SCHEMA_IDENTIFIER = "schemaIdentifier";
    public static final String CA_UNIQUE_IDENTIFIER = "uniqueIdentifier";
    public static final String CA_SOAP_DEFINITION = "soapDefinition";
    public static final String CA_UPLOAD_FORM_BUILDER = "uploadFormBuilder";
    public static final String CA_QUERY_WIDGET = "queryWidget";
    public static final String CA_XSLT_WITHOUT_PROPERTIES = "xsltWithoutProperties";
    public static final String CA_MERGE_XSLT = "mergeXslt";
    public static final String CA_MPS_MERGE_XSLT = "masterPlannerConfigMergeXslt";
    public static final String SCHEMA = "schema";
    public static final String QUERY_WIDGET_CACHE = "queryWidget";


    /**
     * Constant For Date/Time/Datetime Duration
     */
    public static final String DURATION_YEARS = "years";
    public static final String DURATION_MONTHS = "months";
    public static final String DURATION_DAYS = "days";
    public static final String DURATION_HOURS = "hours";
    public static final String DURATION_MINUTES = "minutes";
    public static final String DURATION_SECONDS = "seconds";
    public static final String DURATION_ADD = "add";
    public static final String DURATION_SUBTRACT = "subtract";
    public static final String CURRENT = "current";
    public static final String DURATION_UNIT_DAY = "D";
    public static final String DURATION_UNIT_YEAR = "Y";
    public static final String DURATION_UNIT_MONTH = "M";
    public static final String DURATION_UNIT_MINUTE = "m";
    public static final String DURATION_UNIT_HOUR = "H";
    public static final String DURATION_UNIT_SECOND = "s";
    public static final String FRACTION_OF_SECOND_WITH_ZERO_TIMEZONE = ".000Z";
    public static final String ISO_DATE_TIME_SEPARATOR = "T";
    public static final int TOTAL_DAYS = 365;
    public static final long TOTAL_DAYS_IN_LONG = 365L;

    /**
     * Email Constants
     */
    public static final String EMAIL_QUEUE_SUFFIX = "_Email_Queue";
    public static final String EMAIL_TYPE_COMBINE = "combine";
    public static final String EMAIL_SUBJECT = "emailSubject";
    public static final String EMAIL_BODY = "emailBody";
    public static final String EMAIL_ATTACHMENT_FAILED_SUBJECT_SUFFIX = " (Attachment Failed)";
    public static final String EMAIL_ATTACHMENT_SIZE_LIMIT_EXCEEDED = "Note: The attachment can't be sent as it "
        + "exceeds the size limit of 20 MB.";
    public static final int EMAIL_DOCUMENT_RETRIEVE_BATCH_SIZE = 2500;
    public static final String FAILED_TO_SEND_EMAIL_EXCEPTION = "Failed to Send Email, Exception";
    public static final String BREAK_TAG = "\n\t </br>";
    public static final String EMAIL_ADDRESSES = "EmailAddresses";
    public static final String EMAIL_ADDRESSES_FROM_DYNAMIC_QUERY = "emailAddressesFromDynamicQuery";
    public static final String EMAIL_ADDRESS = "emailAddress";

    /**
     * Mime Type Constants
     */
    public static final String XLSX_MIME_TYPE = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    public static final String PARQUET_MIME_TYPE = "application/vnd.apache.parquet";
    public static final String EXCEL_MIME_TYPE = "application/vnd.ms-excel";

    /**
     * Extension Constants
     */
    public static final String EXCEL_FILE_EXTENSION = ".xlsx";

    /**
     * Not Available and Null
     */
    public static final String NOT_AVAILABLE = "Not Available";
    public static final String NULL = "null";

    /**
     * Exception Type Constants
     */
    public static final String MESSAGE_SUBMISSION_EXCEEDED_EXCEPTION = "MessageSubmissionExceededException";
    public static final String READ_TRIPLE_WITH_GRAPH_PAGINATION_SUCCESSFUL =
        "Read Triple with Graph Pagination Successful";


    /**
     * Admin user and role constants
     */
    public static final String ADMIN_USER_NAME = "_admin";
    public static final String FIRST_NAME = "Company";
    public static final String LAST_NAME = "Admin";
    public static final String GENDER = "Male";
    public static final String PHONE_NUMBER = "1234567890";
    public static final String LOCALE = "en-US";
    public static final String ADMIN_TIME_ZONE = "America/New_York";
    public static final String ADDRESS_LINE = "1000 Parkwood Cir SE #950";
    public static final String COUNTRY = "usa";
    public static final String STATE = "ga";
    public static final String CITY = "Atlanta";
    public static final String POSTAL_CODE = "30339";
    public static final String ADMIN_STATUS = "Active";
    public static final String ADMIN_SOURCE_TYPE = "System";
    public static final String ADMIN_SOURCE = "System Created";
    public static final String ADMIN_ROLE_NAME = "CompanyAdminRole";

    public static final String ADMIN_USER_GROUP_NAME = "CompanyAdminUserGroup";
    public static final String CONFIGURE = "Configure";
    public static final String DESIGN = "Design";
    public static final String SSO_USER_ID_XPATH = "/user/ssoUserId";
    public static final String USERNAME_XPATH = "/user/userName";
    public static final String USER_TYPE = "internal";
    public static final String UCBOS_ADMIN_ROLE = "ITOAdminRole";

    public static final String UCBOS_ADMIN_USER_GROUP = "ITOAdminUserGroup";

    /**
     * Upload Form Builder Constants
     */
    public static final String SCHEMA_ATTACHMENT_SCHEMA_NAME_XPATH = "/uploadformbuilder/schemaName";
    public static final String SCHEMA_ATTACHMENT_NAME_XPATH = "/uploadformbuilder/attachmentfieldlist/attachmentName";
    public static final String UPLOAD_FORM_BUILDER_FORM_NAME_XPATH = "/uploadformbuilder/formName";
    public static final String UPLOAD_FORM_BUILDER_LINK_URI_XPATH = "/uploadformbuilder/linkURI";
    public static final String UPLOAD_FORM_BUILDER_LINK_FIELD_XPATH = "/uploadformbuilder/linkField";
    public static final String UPLOAD_FORM_BUILDER_SCHEMA_XPATH = "/uploadformbuilder/schema";
    public static final String MARKLOGIC_FUNCTION_TRUE = "fn:true()";

    /**
     * MasterPlannerConfig Constants
     */
    public static final String MASTER_PLANNER_CONFIG = "masterplannerconfig";
    public static final String[] MASTER_PLANNER_CONFIG_COLLECTIONS = {MASTER_PLANNER_CONFIG, DASHBOARD_TYPE_SERVICE};
    public static final String MASTER_PLANNER_CONFIG_PREFIX = "/ucbos/masterplannerconfig/";
    public static final String MASTER_PLANNER_CONFIG_NAME_XPATH = "/masterPlannerConfig/masterPlannerConfigName";
    public static final String MASTER_PLANNER_CONFIG_MAPPING_XPATH =
        "/masterPlannerConfig/targetSchemaConfigs/targetSchemaConfig/schemaMappingNames/schemaMappingName";
    public static final String[] MASTER_PLANNER_CONFIG_XSLT_COLLECTIONS = {"xslt"};
    public static final String RETRIEVE_DRAFT = "retrieveDraft";
    public static final String MAPPING = "mapping";
    public static final String VALIDATION_OVERRIDE = "validationOverride";
    public static final String PRE_VALIDATION_OVERRIDE = "preValidationOverride";
    public static final String POST_VALIDATION_OVERRIDE = "postValidationOverride";
    public static final String SAVE_VALIDATION_OVERRIDE = "saveValidationOverride";
    public static final String MASTER_PLANNER_QUEUE_SUFFIX = "_Master_Planner_Processing_Queue";
    public static final String DRAFT_CREATION_TIMESTAMP = "timeStamp";
    public static final String MULTI_SCHEMA_DRAFT_COLLECTION = "multischemadraft";
    public static final String TRANSACTION_COLLECTION = "transaction";
    public static final String DRAFT_SUFFIX = "_draft";
    public static final String DOCS_SUFFIX = "_Docs";
    public static final String LOCKED_OBJECTS_URI_MAP = "lockedObjectsURIMap";
    public static final String PROCESS_ID = "processId";
    public static final String OPERATION_MODE_TYPE = "operationModeType";
    public static final String VALIDATION = "validation";
    public static final String PRE_VALIDATION = "preValidation";
    public static final String POST_VALIDATION = "postValidation";
    public static final String SAVE_VALIDATION = "saveValidation";
    public static final String VALIDATION_PARAM = "validationParam";
    public static final String SOURCE_SCHEMA_DOCUMENT_URI = "sourceSchemaDocumentUri";
    public static final String PRE_VALIDATION_WARNING = "preValidationWarning";
    public static final String POST_VALIDATION_WARNING = "postValidationWarning";
    public static final String SAVE_VALIDATION_WARNING = "saveValidationWarning";
    public static final String WARNING_VALIDATION_EVALUATION_FAILED = "Selected documents is not satisfying "
        + "the condition, Please select \"Approve\" to proceed, and \"Reject\" to cancel.";
    public static final String MASTER_PLANNER = "masterplanner";
    public static final String MASTER_PLANNER_CONFIG_NAME = "masterPlannerConfigName";
    public static final String DRAFT_COMPUTATION = "draftComputation";
    public static final String SAVE_COMPUTATION = "saveComputation";
    public static final String PRIMARY_TARGET_SCHEMA_NAME = "primaryTargetSchemaName";
    public static final String TARGET_SAME_AS_SOURCE = "targetSameAsSource";
    public static final String DRAFT_DOCUMENT_PREFIX = "/ucbos/serviceTracker/draft/";
    public static final String ACTION_BUTTON_DETAILS = "actionButtonDetails";
    public static final String TARGET_SCHEMA_CONFIG_MAP = "targetSchemaConfigMap";
    public static final String DRAFT_DOCUMENT_ROOT_NODE = "draft";
    public static final String SOURCE_SUFFIX = "_Source";
    public static final String TARGET_SUFFIX = "_Target";
    public static final String SERVICE_TRACKER_URI = "serviceTrackerUri";
    public static final String PROCESS_TYPE = "processType";
    public static final String COMPUTATION_CONFIG_DETAIL = "computationConfigDetail";
    public static final String EVALUATE_AND_UPDATE_OUT_PUT = "evaluateAndUpdateOutput";
    public static final String PASSED_URIS = "passedUris";
    public static final String FAILED_URIS = "failedUris";
    public static final String SKIPPED_URIS = "skippedUris";
    public static final String FLOW_TYPE_CRUD = "CRUD";
    public static final String LIST_VIEW_FOR_DRAFT_OBJECTS = "getListViewforDraftSchema";
    public static final String MASTER_PLANNER_SCHEMA_NAME = "Schema Name";
    public static final String TARGET_DRAFT_DOCUMENT = "targetDraftDocument";
    public static final String PRIMARY_TARGET_DRAFT_DOCUMENT_URI = "primaryTargetDraftDocumentURI";
    public static final String WARNING = "warning";
    public static final String PARTIAL = "partial";
    public static final String EVALUATE_AND_FILTER_WARNING_VALUE = "evaluateAndFilterWarningValue";
    public static final String SCHEMA_QUERY = "schemaQuery";
    public static final String PRIMARY_SCHEMA_UI_PRAM = "primarySchemaUIPram";
    public static final String SPLIT_AND_COMBINE = "Split And Combine";
    public static final String SEQUENCE_UPDATE = "sequenceUpdate";
    public static final String QUERY_END = "');\n";
    public static final String ELEMENT_TAG = ", element ";
    public static final String MODE_OF_OPERATION = "modeOfOperation";
    public static final String VALIDATION_TYPE = "validationType";
    public static final String FAILED_SCHEMA_DOC_URI = "failedSchemaDocUri";
    public static final String ACCEPT_PARTIAL = "acceptPartial";
    public static final String EVALUATE_AND_FILTER_NAME = "evaluateAndFilterName";
    public static final String VALIDATION_PARAMS = "validationParam";
    public static final String IS_SAFE_MODE = "isSafeMode";
    public static final String IS_SECONDARY = "isSecondary";
    public static final String LOOP_VARIABLES = "loopVariables";
    public static final String COLLECTION_LIST = "collectionList";
    public static final String COLLECTION_QUERIES = "collectionQueries";
    public static final String DETAIL_LEVEL_VARIABLES = "detailLevelVariables";
    public static final String ROOT_ELEMENT = "rootElementName";
    public static final String WIDGET_CONFIG_ID = "widgetConfigId";
    public static final String DECLARATION_VARIABLES = "declarationVariables";
    public static final String NEW = "New";
    public static final String ADD_TO = "AddTo";
    public static final String SAVE = "Save";
    public static final String PRIMARY_SCHEMA_DOCUMENT_URI = "primarySchemaDocumentURI";
    public static final String MERGE_XSLT_URI_PREFIX = "/ucbos/mergexslt/masterplannerconfig/";
    public static final String TARGET_XML_CONTENT = "targetXmlContent";
    public static final String VALIDATION_MAP = "validationMap";
    public static final String EVALUATE_AND_FILTER = "evaluateandfilter";
    public static final String PASSED_SCHEMA_DOC_URI = "passedSchemaDocUri";
    public static final String UNDERSCORE_PASSED = "_passed";
    public static final String UNDERSCORE_FAILED = "_failed";
    public static final String UNDERSCORE_PARTIAL_URI = "_partialUri";
    public static final String RULE = "rule";
    public static final String RULE_YES_FLOW = "Yes";
    public static final String RULE_NO_FLOW = "No";
    public static final String BATCH_START = "$BATCH_START";
    public static final String BATCH_END = "$BATCH_END";
    public static final int MASTER_PLANNER_BATCH_SIZE = 500;
    public static final int MASTER_PLANNER_1K_BATCH = 1000;
    public static final int MASTER_PLANNER_5K_BATCH = 5000;
    public static final String MASTER_PLANNER_UI_ACTION = "masterPlannerUIAction";
    public static final String MASTER_PLANNER_IS_PRIMARY_ONLY = "isPrimaryOnly";
    public static final String COMPLETED_SCHEMA_LIST = "saveCompletedSchemaList";
    public static final String PRIMARY_SCHEMA_DOC_QUERY = "primarySchemaDocQuery";
    public static final String EMPTY_SEQUENCE = "()";
    public static final String EVALUATE_AND_FILTER_VALIDATION_TYPE = "evaluateandfilter";
    public static final String EVALUATE_AND_FILTER_PARTIAL_TRUE_DEFAULT_WARNING_MESSAGE =
        "Selected documents are not satisfying the condition,\n"
            + "Please select:\n"
            + "\"Accept All\" to proceed with all selected the documents\n"
            + "\"Accept Partial\" to proceed with the documents that are satisfying the conditions\n"
            + "\"Reject\" to cancel.";
    public static final String EVALUATE_AND_FILTER_PARTIAL_FALSE_DEFAULT_WARNING_MESSAGE =
        "Selected documents are not satisfying the condition,\n"
            + "Please select:\n"
            + "\"Accept All\" to proceed with all selected the documents\n" + "\"Reject\" to cancel.";
    public static final String ENF_PARTIAL_TRUE_DEFAULT_WARNING_MESSAGE =
        "Selected documents are not satisfying the condition,\n" + "Please select:\n"
            + "\"Accept All\" to proceed with all selected the documents\n"
            + "\"Accept Partial\" to proceed with the documents that are satisfying the conditions\n"
            + "\"Reject\" to cancel.";
    public static final String ENF_PARTIAL_FALSE_DEFAULT_WARNING_MESSAGE =
        "Selected documents are not satisfying the condition,\n" + "Please select:\n"
            + "\"Accept All\" to proceed with all selected the documents\n" + "\"Reject\" to cancel.";
    public static final String DETAIL_LEVEL_OBJECT = "detailLevelObject";
    public static final String[] RESULT_BEAN_KEY_LIST = {MAPPING, PREVIOUS_ACTION, WIDGET_UNIQUE_ID,
        MASTER_PLANNER_CONFIG_NAME, SOURCE_SCHEMA_DOCUMENT_URI,
        USER_NAME, PRIMARY_TARGET_SCHEMA_NAME, PRIMARY_TARGET_DRAFT_DOCUMENT_URI, "targetSchemaDraftCollection",
        "loopSchemaName, iterationCount, targetDraftDocument"};
    public static final String NEW_OR_ADD_TO_VALIDATION_DEFAULT_ERROR_MESSAGE =
        "Selected document(s) either in Source or Target are not satisfying the condition(s), "
            + "Please contact administrator for the possible causes.";
    public static final String SAVE_VALIDATION_DEFAULT_ERROR_MESSAGE =
        "Document(s) are not satisfying the condition(s), Please contact administrator for the possible causes";
    public static final String[] ERROR_MESSAGES = {"Selected Primary target document", "Few or more secondary target ",
        "Unique Identifier Value Is Empty For Xpath", "Few or more objects"};
    public static final String ERROR_MESSAGE_PREFIX = "Local message: failed to apply resource at eval: Internal "
        + "Server Error. Server Message:";
    public static final String SELECTED_SOURCE_SCHEMA_DOCUMENT_URI = "selectedSourceSchemaDocumentUri";
    public static final String SERVICE_TRACKER_MESSAGE_PREFIX = "_:ERROR:_";
    public static final String TRANSFORMED_DOCUMENT_QUERY = "transformedDocumentQuery";
    public static final String FAILED_TO_PROCESS_MASTER_PLANNER_NEW_ACTION =
        "Failed To Process Master Planner New Action";
    public static final String FAILED_TO_PROCESS_NEW_ACTION = "Failed To Process New Action";
    public static final String SCHEMA_NOT_FOUND_IN_MASTER_PLANNER_CONFIG =
        "Schema {} not found in master planner config {}";
    public static final String ADD_QUERY = "addQuery";
    public static final String COMPUTATION = "Computation";
    public static final String UNDERSCORE_PROCESS = "_Process";
    public static final String FILTER_QUERY = "filterQuery";
    public static final String IS_NEW_SECONDARY_DRAFT = "isNewSecondaryDraft";
    public static final String LOOP_SCHEMA_NAME = "loopSchemaName";
    public static final String IS_DETAIL_LEVEL_SCHEMA_LOOPING = "isDetailLevelSchemaLooping";
    public static final String LOOP_SCHEMA_FAILED_URIS = "loopSchemaFailedUris";
    public static final String[] LOOP_AGGREGATION_FUNCTION = {BaseConstants.SUM_AGGREGATE,
        BaseConstants.COUNT_AGGREGATE, BaseConstants.COUNT_DISTINCT_AGGREGATE,
        BaseConstants.MEAN_AGGREGATE_VALUE};
    public static final String ITERATION_COUNT = "iterationCont";
    public static final String SCHEMA_SUCCESS_URI_MAP = "schemaSuccessUriMap";
    public static final String TARGET_SOURCE_URI_MAP = "targetSourceUriMap";
    public static final String ENDF_DETAIL_PARENT_XPATH = "detailParentXpath";
    public static final String IS_DETAIL_SELECT_ALL = "isDetailSelectAll";
    public static final String UN_SELECT_OBJECTS_IDENTIFIER = "unSelectedObjectsIdentifiers";
    public static final String SELECTED_OBJECTS_IDENTIFIER = "selectedObjectIdentifiers";
    public static final String DETAIL_OBJECT_IDENTIFIER = "detailObjectIdentifiers";
    public static final String FAILED_SCHEMA_DETAIL_OBJECTS = "failedSchemaDetailObject";
    public static final String PROCESSING_PRIMARY_DOC_URI = "processingPrimaryDocUri";
    public static final String IS_SPLIT_AND_COMBINE = "isSplitAndCombine";
    public static final String IS_PRIMARY_ONLY_CONFIGURED = "isPrimaryOnlyConfigured";
    public static final String EVALUATE_AND_FILTER_FROM_SCHEMA_NAMES = "evaluateAndFilterFromSchemaNames";
    public static final String PROCESSED_PRIMARY_DOC_URI = "processedPrimaryDocUri";
    public static final String LOGGER_ERROR_BEGIN = "\u001B[31m";
    public static final String LOGGER_ERROR_END = "\u001B[0m";
    public static final String MPS_TARGET_SCHEMA_NAME = "mpsTargetSchemaNames";
    public static final String FAILED_SCHEMA_URIS = "failed";
    public static final String WARNING_INVALID_FLOW_TYPE = "Invalid flow type";
    public static final String PRIMARY_DRAFT_DOC_URI = "primaryUri";
    public static final String PRIMARY_TARGET_EXISTS = "primaryTargetExists";

    // Query Constants for Master Planner Service
    public static final String QUERY_STRING_JOIN_BEGIN = "('";
    public static final String QUERY_STRING_JOIN_COMMA = "',\n'";
    public static final String QUERY_STRING_JOIN_END = "')";
    public static final String QUERY_DOLLAR_PREFIX = "$";
    public static final String QUERY_URIS_SUFFIX = "_URIs";
    public static final String QUERY_SPACE = " ";
    public static final String QUERY_PLUS = "+";
    public static final String QUERY_COMMA = ",";
    public static final String DRAFT_XML_DETAIL = "getXMLDetailsForDraftSchema";
    public static final String SAVE_DRAFT_XML = "saveDraftSchemaObject";
    public static final String GET_FAILED_OBJECT_UID = "getFailedObjectUID";
    public static final String REJECT_SAVE_VALIDATION = "rejectSaveValidation";
    public static final String FAILED_URI_LIST = "failedURIList";
    public static final String PARTIAL_URI_LIST = "partialURIList";
    public static final String AGGREGATE_XPATH_LIST = "aggregateXpathList";
    public static final String STATUS_MESSAGE = "statusMessage";

    /**
     * Service tracker Constants
     */
    public static final String SERVICE_TRACKER_PREFIX = "/ucbos/serviceTracker/";
    public static final String[] SERVICE_TRACKER_COLLECTIONS = {"servicetracker", DASHBOARD_TYPE_SERVICE};
    public static final String STATUS_IN_PROGRESS = "in-progress";
    public static final String STATUS_ERROR = "error";
    public static final String STATUS_COMPLETED = "completed";
    public static final String DRAFT = "Draft";
    public static final String DRAFT_TAG = "draft";
    public static final String SERVICE_TRACKER = "serviceTracker";
    public static final String SERVICE_TRACKER_EXISTS = "serviceTrackerExists";
    public static final String RETRIEVE_SERVICE_TRACKER = "retrieveServiceTracker";
    public static final String CANCEL_DRAFT = "cancelDraft";
    public static final String DELETE_DRAFT = "deleteDraft";
    public static final String DRAFT_INITIATED_MESSAGE = "Creating draft object initiated";
    public static final String DRAFT_COMPLETED_MESSAGE = "Created draft object";
    public static final String UI_PARAM = "uiParam";
    public static final String SERVICE_TRACKER_NEW_ACTION_MESSAGE = "Creating %s object from %s object(s)";
    public static final String SERVICE_TRACKER_ADD_TO_ACTION_MESSAGE = "Adding %s object(s) to %s object";
    public static final String SAVE_REJECT_ACTION_STATUS_MESSAGE =
        "Save disrupted due to the Reject Action. Please make necessary changes and re-save.";
    /**
     * Constant for Optimistic locking
     */
    public static final String DOCUMENT_DESCRIPTOR_VERSION = "documentdescriptorversion";
    public static final String INTEGER_DATA_TYPE_PARSER = "xs:integer";
    public static final String DATE_DATA_TYPE_PARSER = "xs:date";
    public static final String DATE_TIME_DATA_TYPE_PARSER = "xs:dateTime";
    public static final String TIME_DATA_TYPE_PARSER = "xs:time";
    public static final String DOUBLE_DATA_TYPE_PARSER = "xs:decimal";
    public static final String LONG_DATA_TYPE_PARSER = "xs:long";
    public static final String BOOLEAN_DATA_TYPE_PARSER = "xs:boolean";
    public static final String STRING_DATA_TYPE_PARSER = "xs:string";

    /**
     * Notification Constants
     */
    public static final String NOTIFICATION_PREFIX = "/ucbos/notification/";
    public static final String[] NOTIFICATION_COLLECTIONS = {"notification", DASHBOARD_TYPE_SERVICE};
    public static final String NOTIFICATION_USERNAME_XPATH = "/notification/userName";
    public static final String NOTIFICATION_VIEWED_XPATH = "/notification/notificationViewed";
    public static final String DOCUMENT_COUNT = "documentCount";
    public static final String LOGGED_IN_USERNAME = "loggedInUserName";

    /**
     * Marklogic Constants
     */
    public static final String CONTENT_WRONG_VERSION = "RESTAPI-CONTENTWRONGVERSION";
    public static final String RANGE_INDEX = "XDMP-RANGEINDEX";
    public static final String DISABLED_VALUE = "disabled";

    /**
     * XSLT Constants
     */
    public static final String XSLT_MIN_OCCURS = "minOccurs";
    public static final String XSLT_DATA_TYPE = "dataType";
    public static final String XSLT_ERROR_MESSAGE = "element do not have value";
    public static final String BINARY_REGEX = "(^[01][01 ]+[01]$)|[\\\u0000-\\\u0007\\\u000E-\\\u001F]+";
    public static final String CREATED_CHOOSE_NODE = "Created Choose Node {}";
    public static final String CREATED_VALUE_NODE = "Created Value Node {}";
    public static final String CREATED_COPY_NODE = "Created Copy Node {}";
    public static final String DAY_TIME_DURATION = "xs:dayTimeDuration('P";
    public static final String FORMAT_NUMBER = "format-number(($";
    public static final String CREATING_DOCUMENT_WITH_DOCUMENT_URI = "Creating Document with Document URI {}";
    public static final String FAILED_TO_SAVE_XSLT_DOCUMENT = "Failed to Save XSLT Document, Exception";
    public static final String FAILED_TO_RETRIEVE_XSLT_DOCUMENT = "Failed to Retrieve Xslt Document, Exception";
    public static final String ACTION_QUEUE_SUFFIX = "_Action_Queue";
    public static final String WORKFLOW_REPROCESS_QUEUE_SUFFIX = "_Workflow_Reprocess_Queue";
    public static final String INPUT = "Input";
    public static final String OUTPUT = "Output";
    public static final String SOURCE_INPUT = "sourceInput";
    public static final String HEADER_LEVEL = "HeaderLevel";
    public static final String SCHEMA_INPUT_QUERY = "schemaInputQuery";
    public static final String UPDATE_QUERY = "updateQuery";
    public static final String SOURCE_OUTPUT = "schemaOutput";
    public static final String SOURCE_SCHEMA_INPUT = "sourceSchemaInput";
    public static final String SOURCE_SCHEMA_OBJECT_URI = "sourceSchemaObjectURI";
    public static final String REMOVE_SPECIAL_CHAR_REGEX = "[^a-zA-Z0-9\\s]";

    /**
     * UCBOS Help Feature Constants
     */
    public static final String HELP_DOCUMENT_PREFIX = "/ucbos/help/";
    public static final String AUDIT_HELP_DOCUMENT_PREFIX = "/ucbos/help/audit/";
    public static final String CUSTOM_HELP_DOCUMENT_PREFIX = "/ucbos/help/custom/";
    public static final String CUSTOM_AUDIT_HELP_DOCUMENT_PREFIX = "/ucbos/help/audit/custom/";
    public static final String[] HELP_DOCUMENT_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "help"};
    public static final String BASE_CONTENT = "basecontent";
    public static final String CUSTOM_CONTENT = "customcontent";
    public static final String HELP_CONTENT = "helpContent";
    public static final String ACTIVE_MODULES = "activeModules";
    public static final String EXTENSION_DATABASE_NAME = "companyExtensionDatabaseName";
    public static final String COMPANY_CREATION_QUEUE = "Company_Creation_Queue";
    public static final String CONFIG_TYPE = "configGuide";
    public static final String CONFIG_ADDON_TYPE = "configAddOnGuide";
    public static final String EXECUTION_TYPE = "executionGuide";
    public static final String EXECUTION_ADDON_TYPE = "executionAddOnGuide";
    public static final String CONFIG_ADDON_URI_PREFIX = "/help/configaddonguide/";
    public static final String EXECUTION_URI_PREFIX = "/help/executionguide/";
    public static final String EXECUTION_ADDON_URI_PREFIX = "/help/executionaddonguide/";
    public static final String CONFIG_URI_PREFIX = "/help/configguide/";
    public static final String MODULE_VALUE = "moduleValue";
    public static final String MODULE_CODE = "moduleCode";

    /**
     * Hierarchy Access Level Schema Query Constants
     */
    public static final String HIERARCHY_ACCESS_LEVEL_SCHEMA_QUERY_PREFIX = "/ucbos/hierarchyaccesslevelschemaquery/";
    public static final String[] HIERARCHY_ACCESS_LEVEL_SCHEMA_QUERY_COLLECTION = {DASHBOARD_TYPE_SERVICE,
        "hierarchyaccesslevelschemaquery"};
    public static final String HIERARCHY_ACCESS_LEVELS = "hierarchyAccessLevel";
    public static final String NO_QUERY_EXISTS_FOR_HIERARCHY_ACCESS_LEVELS =
        "No query exists for hierarchy access levels";
    public static final String HIERARCHY_QUERY_GENERATION_EXCEPTION = "UCBOS:ACCESS LEVEL ELEMENT LINKAGE MISSING";

    /**
     * JSON Helper Constants
     */
    public static final Character GREATER_THAN_CHARACTER = '>';
    public static final Character LESSER_THAN_CHARACTER = '<';
    public static final Character EQUALS_OPERATOR_CHARACTER = '=';
    public static final Character FORWARD_SLASH_CHARACTER = '/';
    public static final Character EXCLAMATION_CHARACTER = '!';
    public static final Character PARAMETER_MARKER_CHARACTER = '?';
    public static final Character HYPHEN_CHARACTER = '-';
    public static final Character CHARACTER_ZERO = '0';
    public static final Character CHARACTER_NINE = '9';
    public static final String NULL_ATTR = "xsi:nil";
    public static final String CDATA = "CDATA";
    public static final String SKIP_PAST_PATTERN1 = "-->";
    public static final String SKIP_PAST_PATTERN2 = "?>";
    public static final String MISSHAPED_TAG = "Misshaped tag";
    public static final String SCHEMA_NAMES = "SchemaNames";
    public static final String SCHEMA_NAME_LIST = "schemaNameList";

    /**
     * Export database constants
     */
    public static final String COMPANY_METADATA = "/companymetadata/";
    public static final String CONTENT_DATABASE_HTTP_SERVER_PORT = "contentDatabaseHttpServerPort";
    public static final String EXTENSION_DATABASE_HTTP_SERVER_PORT = "extensionDatabaseHttpServerPort";
    public static final String GET_COMPANY_METADATA_MAP = "Get Company MetadataMap";

    /**
     * Quick Access constants
     */
    public static final String DEFAULT_FOR_MYSELF = "defaultForMyself";
    public static final String DEFAULT_FOR_USER_GROUP = "defaultForUserGroups";
    public static final String BOOKMARK_ADD = "add";
    public static final String BOOKMARK_UPDATE = "update";
    public static final String DEFAULT_FOR_BOTH = "defaultForBoth";

    /**
     * URI Constants
     */
    public static final String LINKED_URI = "linkedURI";
    public static final String LINK_URI = "linkURI";
    public static final String LINK_FIELD = "linkField";
    public static final String UNIQUE_IDENTIFIERS_VALUE = "uniqueIdentifiersValue";

    /**
     * Database Constants
     */
    public static final String EXTENSION_DATABASE_SUFFIX = "-extension";
    public static final String IMPORT_IS_NOT_ALLOWED_FOR_UCBOS_COMPANY = "Import is not allowed for UCBOS company";
    public static final String WINDOWS = "windows";
    public static final String MINIMUM_REQUIRED_SPACE_IS_NOT_AVAILABLE = "Minimum Required Space is not Available";
    public static final String LINUX = "linux";
    public static final String OS_NAME = "os.name";

    /**
     * S3 Storage Constants
     */
    public static final String S3_STORAGE_SUFFIX = "-s3Storage";
    public static final String S3_FILE_PATH = "s3FilePath";
    public static final String EXPORT_TYPE_S3 = "S3";
    public static final String ASYN_MESSAGE = "AsyncMsg";
    public static final String CUSTOM_PROPERTIES = "customProperties";

    /**
     * Audit constants
     */
    public static final String FLOW_TYPE = "flowType";
    public static final String FLOW_TYPE_ENDPOINT = "endpoint";
    public static final String WORKFLOW_SERVICE_NAME = "Workflow";
    public static final String TYPE = "type";
    public static final String TRANSACTION_DOC_URI = "transactionDocURI";
    public static final String INCOMING_DOC_URI = "incomingDocURI";
    public static final String PARENT_INCOMING_DOCUMENT_URI = "parentIncomingDocumentUri";
    public static final String PARENT_TRANSACTION_DOCUMENT_URI = "parentTransactionDocumentUri";
    public static final String EXEC_WORKFLOW_COUNT = "execWorkflowCount";
    public static final String EXEC_INTEGRATION_COUNT = "execIntegrationCount";
    public static final String INTEGRATION_STATUS = "integrationStatus";
    public static final String REPROCESSED = "reprocessed";
    public static final String TRANSACTION_UNIQUE_ID = "transactionUniqueId";
    public static final String TRANSACTION_SPLIT_INDEX = "transactionSplitIndex";
    public static final String ERROR_MSG_DETAIL = "errorMsgDetail";
    public static final String STATUS_MSG_DETAIL = "statusMsgDetail";
    public static final String OUTCOME = "outcome";
    public static final String TRANSLATOR_STATUS = "translatorStatus";
    public static final String TRANSLATED_DOC_URI = "translatedDocUri";
    public static final String STATUS_MSG_DESC = "statusMsgDesc";
    public static final String RESPONSE_STRING = "responseString";
    public static final String RESPONSE_OUTPUT_MAP = "responseOutputMap";
    public static final String WORKFLOW_STATUS = "workflowStatus";
    public static final String REPROCESSED_AUDIT_URI = "reprocessedAuditUri";
    public static final String PROCESS_START_TIME = "processStartTime";
    public static final String ORIGINAL_FILE_NAME = "originalFileName";
    public static final String SPLIT_INDEX = "splitIndex";
    public static final String ACTION_BUTTON_NAME = "actionButtonName";
    public static final String INTEGRATION = "Integration";
    public static final String TRANSACTION_AUDIT = "transactionAudit";
    public static final String TRANSACTION_AUDIT_FILTER = "transactionAuditFilter";
    public static final String SAVED_FILTER_NAME = "savedFilterName";
    public static final String SORTING_QUERY = "(SORTING_QUERY)";
    public static final String COLUMN_FILTER_QUERY = "(COLUMN_FILTER_QUERY)";
    public static final String DRILLED_DOWN_COLUMN_VALUES = "DRILLED_DOWN_COLUMN_VALUES";
    public static final String AUDIT_WIDGET_FILTER = "auditwidgetfilter";
    public static final String INTEGRATION_AUDIT = "integrationAudit";
    public static final String WORK_FLOW_AUDIT = "workflowAudit";
    public static final String TRANSLATOR_AUDIT = "translatorAudit";
    public static final String REPROCESS = "reprocess";
    public static final String SUCCESS_STATUS_MESSAGE = "Incoming object processed successfully";
    public static final String TRANSLATOR = "translator";
    public static final String CUSTOM_EXCEPTION = "customException";
    public static final String AUDIT_URI_PREFIX = "/ucbos/transactionAudit/";
    public static final String REPROCESS_WORKFLOWS = "reprocessWorkflowList";
    public static final String IS_PARENT_DOC_REPROCESSED = "isParentDocReprocessed";
    public static final String IS_MULTIPLE_DOC_SELECTED = "isMultipleDocSelected";
    public static final String DOCUMENT_STRING = "documentString";
    public static final String DOC_URI_MAP = "docURIMap";
    public static final String REPROCESSING_TRANSACTION_DOC_URI = "reprocessingTransactionDocUri";
    public static final String IS_REPROCESS_WORKFLOW = "isReprocessWorkflow";
    public static final String IS_SUB_WORK_FLOW = "isSubWorkFlow";
    public static final String TYPE_IS_NOT_VALID = "Type {} is not a valid";
    public static final String IS_NESTED_SUB_WORK_FLOW = "isNestedSubWorkflow";
    public static final String IS_FORM_FLOW = "isFormFlow";
    public static final String SKIP_AUDIT_CREATION = "skipAuditCreation";
    public static final String IS_ML_WORKSPACE = "isMLWorkspace";
    public static final String LOOP_URI_PREFIX = "Loop_";
    public static final String LOOP_URI_SUFFIX = "_uri";
    public static final String AUDIT_WIDGET_FILTER_NAME = "auditWidgetFilterName";
    public static final String API_EXECUTOR_ID = "apiExecutorId";
    public static final String API_AUDIT_REQUEST_URI = "requestUri";
    public static final String API_AUDIT_RESPONSE_URI = "responseUri";
    public static final String API_AUDIT_RESPONSE_STATUS_CODE = "statusCode";
    public static final String API_AUDIT_REASON_PHRASE = "reasonPhrase";
    public static final String REASON_PHRASE_FOR_CODE_599 = "Network Connect Timeout";
    public static final String API_URL = "url";
    public static final String API_METHOD = "method";
    public static final String API_HEADERS = "headers";
    public static final String API_BODY = "body";
    public static final String API_SCHEMA_VALIDATION_RESULT = "schemaValidationResult";
    public static final String API_NODE = "apiNode";
    public static final String REQUEST = "request";
    public static final String RESPONSE = "response";
    public static final String REDIRECT_PERFORMED = "redirectPerformed";
    public static final String REDIRECT_ERROR = "redirectError";
    public static final String REDIRECT_COUNT = "redirectCount";
    public static final String IS_VALIDATE = "isValidate";

    /**
     * Transform and translate constants
     */
    public static final String TRANSFORM_AND_TRANSLATE_PREFIX = "/ucbos/transformAndTranslateConfig/";
    public static final String TRANSFORM_AND_TRANSLATE_NAME_XPATH =
        "/transformandtranslateConfig/transformAndTranslateConfigName";
    public static final String COMBINED = "Combined";
    public static final String INDIVIDUAL = "Individual";
    public static final String NO_MAPPING_TYPE = "No Mapping";
    public static final String SINGLE_MAPPING_TYPE = "Single Mapping";
    public static final String MULTIPLE_MAPPING_TYPE = "Multiple Mappings";
    public static final String SINGLE_FILE = "Single file";
    public static final String MULTI_FILE = "Multi file";
    public static final String TRANSFORM_AND_TRANSLATE_FAILED_TO_PROCESS_DOCUMENTS_FOR_DOWNLOAD =
        "Failed to process documents";
    public static final String TRANSFORM_AND_TRANSLATE_EMAIL_SUCCESSFUL = "Email sent successfully!";
    public static final String TRANSFORM_AND_TRANSLATE_EMAIL_FAILED = "Failed to send Email.";
    public static final String TRANSFORM_AND_TRANSLATE_EXPORT_SUCCESSFUL = "Exported successfully!";
    public static final String TRANSFORM_AND_TRANSLATE_EXPORT_FAILED = "Failed to Export.";
    public static final String TRANSFORM_AND_TRANSLATE_XSLT_PREFIX = "/ucbos/xslt/transformAndTranslate/";
    public static final int SPLIT_URI_SIZE = 10000;
    public static final String PARENT_PREFIX = "Parent_";
    public static final String CHILD_PREFIX = "Child_";
    public static final String SELECTED_SCHEMA_NAME = "selectedSchemaName";
    public static final String FAILED_TO_RETRIEVED_DOCUMENTS = "Failed to retrieved documents.";
    public static final String TRANSFORM_AND_TRANSLATE_NAME = "transformAndTranslateName";
    public static final String TRANFORM_AND_TRANSLATE_PRIMARY_SCHEMA_XPATH = "/transformandtranslateConfig/primarySchemaName";

    /**
     * UI JSON Constants
     */
    public static final String UI_JSON_DATATYPE = "base";

    /**
     * Archive And Purge Constants
     */
    public static final String ARCHIVE_PURGE_CONFIG = "archivepurgeconfig";
    public static final String ARCHIVE_PURGE_CONFIG_PREFIX = "/ucbos/archiveandpurge/";
    public static final String SCHEDULED_TASK_QUERY_PREFIX = "/ucbos/scheduledtaskquery/";
    public static final String[] ARCHIVE_PURGE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, ARCHIVE_PURGE_CONFIG};
    public static final String[] SCHEDULE_TASK_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "scheduledtaskquery"};
    public static final String HOURLY_SCHEDULED_TASK = "hourly";
    public static final String DAILY_SCHEDULED_TASK = "daily";
    public static final String WEEKLY_SCHEDULED_TASK = "weekly";
    public static final String MONTHLY_SCHEDULED_TASK = "monthly";
    public static final String ONCE_SCHEDULED_TASK = "once";
    public static final String SCHEDULER_TASK_PERIOD = "taskPeriod";
    public static final String SCHEDULER_TASK_START_TIME = "taskStartTime";
    public static final String SCHEDULER_TASK_DAYS = "days";
    public static final String SCHEDULER_TASK_MONTH_DAY = "taskMonthDay";
    public static final String SCHEDULER_TASK_START_DATE_TIME = "taskStartDateTime";
    public static final String SCHEDULER_TASK_TYPE_PURGE = "Purge";
    public static final String SCHEDULER_TASK_TYPE_ARCHIVE = "Archive";
    public static final String SCHEDULER_TASK_ACTIVE = "active";
    public static final String SCHEDULER_TASK_PERIOD_VALUE = "1";
    public static final String SCHEDULER_TASK_START_TIME_VALUE = "00:00:00.00";
    public static final String INTEGRATION_AUDIT_PURGE_TASK_PATH =
        "/ucbos/scheduledtaskquery/integrationAuditPurge.xqy";
    public static final String ARCHIVE_PURGE_CONFIG_STATUS_XPATH = "/archivePurgeConfig/status";
    public static final String ARCHIVE_PURGE_TASK_HISTORY_PREFIX = "/ucbos/archiveandpurge/history/";
    public static final String ARCHIVE_PURGE_HISTORY_JOB_NAME_PATH = "/archivePurgeHistory/archivePurgeJobName";
    public static final String ARCHIVE_PURGE_HISTORY = "archivepurgehistory";
    public static final String ARCHIVE_PURGE_JOB_NAME = "archivePurgeJobName";
    public static final String ARCHIVE_PURGE_SCHEDULER_TASK_TYPE = "ArchivePurge";
    public static final String PURGE_FAILED_MESSAGE_AS_PART_OF_ARCHIVE =
        "Cannot proceed with purge since it has failed to archive the schema data";

    /**
     * Evaluate and Filter Constants
     */
    public static final String EVALUATE_AND_FILTER_PREFIX = "/ucbos/evaluateandfilter/";
    public static final String EVALUATE_AND_FILTER_NAME_XPATH = "/evaluateandfilter/evaluateAndFilterName";
    public static final String WORKFLOW_EVALUATE_AND_FILTER_NAMES_XPATH = "/workflow/evaluateAndFilterNames";
    public static final String WIDGET_EVALUATE_AND_FILTER_NAMES_XPATH = "/widget/evaluateAndFilterNames";
    public static final String INCREMENT = "increment";
    public static final String PERCENTAGE_INCREMENT = "percentageincrement";
    public static final String PERCENTAGE_DECREMENT = "percentagedecrement";
    public static final String IS_WARNING = "_iswarning";
    public static final String IS_PARTIAL = "_isPartial";
    public static final String EVALUATE_CONDITION_FAILED = "Failed to evaluate condition";
    public static final String DATA_TYPE_NOT_SUPPORTED_OF_PARTIAL_CREATION =
        "Data Type {} not supported of partial creation.";
    public static final String CONDITION_QUERY_TO_EXECUTE = "Condition : {} \n Query to execute : {}";
    public static final String IS_DRAFT = "/Draft";
    public static final String LIST1 = "list1";
    public static final String LIST2 = "list2";
    public static final String RESULT_BEAN_FOR_FULL_ALLOCATION = "ResultBean for full allocation";
    public static final String DOUBLE_COLON = "::";
    public static final String EVALUATE_AND_FILTER_RESULT_MAP_FOR_DRAFT_UPDATE =
        "EvaluateAndFilterResultMapForDraftUpdate";
    public static final String IS_PARTIAL_ALLOCATION = "isPartialAllocationCheckRequired";

    /**
     * Download manager constants
     */
    public static final String DOWNLOADS = "downloads";
    public static final String DOWNLOAD_MANAGER = "downloadmanager";
    public static final String DOWNLOAD_STATUS_READY_FOR_DOWNLOAD = "Ready for download";
    public static final String DOWNLOAD_STATUS_COMPLETED = "Completed";
    public static final String DOWNLOAD_TYPE_DATA_DOWNLOAD = "Data Download";
    public static final String DOWNLOAD_TYPE_REPORT_DOWNLOAD = "Report Download";
    public static final String SCHEDULED_TASK_TIME = "00:00:00";
    public static final String DOWNLOAD_MANAGER_TASK_PATH = "/ucbos/scheduledtaskquery/downloadManager.xqy";
    public static final String DOWNLOAD_MANAGER_DOC_URI_XPATH = "/downloadManager/documentUris";
    public static final String DOWNLOAD_MANAGER_UNIQUE_ID = "downloadUniqueId";

    /**
     * Session Tracker constants
     */
    public static final String NEW_LINE = "\n\n\n\n\n";
    public static final String HYPHEN = "-------------------------------------------";

    /**
     * Base Function constants
     */
    public static final String XPATH_DOES_NOT_EXISTS_IN_NODE_MESSAGE = "Xpath {} does not exists in node {}";

    /**
     * Master Planner constants
     */
    public static final String EVALUATE_AND_UPDATE_MASTER_PLANNER_PREFIX = "/ucbos/masterpalnnerconfig/";
    public static final String MASTER_PLANNER_NAME = "masterPlannerName";
    public static final String MASTER_PLANNER_ACTION_TYPE = "actionType";
    public static final String MASTER_PLANNER_ACTION_NAME = "actionName";
    public static final String EVALUATE_AND_UPDATE = "evaluateandupdate";
    public static final String IS_MASTER_PLANNER = "isMasterPlanner";

    public static final String DRAFT_PREFIX = "/draft";
    public static final String DRAFT_SCHEMAS = "draftSchemas";
    public static final String EXECUTE_ON_DRAFT = "executeOnDraft";
    public static final String COLLECTION_TOKENIZER = "__:COLLECTION:__";
    public static final String HIERARCHY_COLLECTION_TOKENIZER = "__:HIERARCHY_COLLECTION:__";
    public static final String USER_NAME_TOKENIZER = "__USERNAME__";
    public static final String EVALUATE_AND_UPDATE_UPDATE_QUERY_COLLECTION_CONSTANT = "COLLECTION__QUERY__";
    public static final String IS_PRIMARY_UPDATE_FROM_SECONDARY = "isUpdatePrimaryFromSecondary";
    public static final String INTEGRATION_SUCCESS = "Integration completed Successfully";
    public static final String INTEGRATION_FAILED = "Integration failed";
    public static final String PRIMARY_SCHEMA_DRAFT_COLLECTION = "primarySchemaDraftCollection";
    public static final String LOGGED_IN_USER = "Logged In User";
    public static final String USER_BASE_HIERARCHY = "User Based Hierarchy";

    /**
     * Collection Constants
     */
    public static final String[] SCHEMA_VIEW_COLLECTION = {DASHBOARD_TYPE_SERVICE, SCHEMA_VIEW};
    public static final String[] PIPELINE_ML_MODEL_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "pipelinemlmodel"};
    public static final String[] EMAIL_TEMPLATE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.EMAIL_TEMPLATE};
    public static final String[] ENTITY_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, ENTITY_CONSTANT};
    public static final String[] HIERARCHY_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, HIERARCHY};

    public static final String[] HIERARCHY_TREE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "hierarchytree"};
    public static final String[] EXTERNAL_SYSTEM_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.EXTERNAL_SYSTEM};
    public static final String[] ENDPOINT_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, ENDPOINT};
    public static final String[] SCHEMA_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, SCHEMA_CONSTANT};
    public static final String[] SCHEMA_DEFINITION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "schemadefinition"};
    public static final String[] COMPANY_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, COMPANY};
    public static final String[] COMPANY_METADATA_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "companymetadata"};
    public static final String[] ELEMENT_PROPERTY_OPERATION_COLLECTIONS = {"elements"};
    public static final String[] RULE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "rule"};
    public static final String[] RULE_SET_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.RULE_SET};
    public static final String[] MENU_CONFIG_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "menuconfig"};
    public static final String[] DASHBOARD_COLLECTIONS = {"dashboard"};
    public static final String[] REF_XML_ELEMENT_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "refxml"};
    public static final String[] DASHBOARD_DETAIL_COLLECTIONS = {UILAYOUT, DASHBOARD};
    public static final String[] FILTER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "filter"};
    public static final String[] TRANSACTION_AUDIT_FILTER_COLLECTIONS =
        {DASHBOARD_TYPE_SERVICE, TRANSACTION_AUDIT_FILTER};
    public static final String[] ASSET_COLLECTIONS = {ASSET};
    public static final String[] UPLOAD_FORM_BUILDER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.UPLOAD_FORM_BUILDER};
    public static final String[] ML_MODEL_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "mlmodelconfig"};
    public static final String[] ML_HISTORY_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "mlhistory"};
    public static final String[] TRAINED_ML_MODEL_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "trainedmlmodel"};
    public static final String[] MODEL_SCHEDULER_HISTORY_COLLECTIONS = {DASHBOARD_TYPE_SERVICE,
        "modelschedulerhistory"};
    public static final String[] DYNAMIC_QUERY_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, DYNAMIC_QUERY_CONSTANT};

    public static final String[] AUDIT_WIDGET_FILTER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, AUDIT_WIDGET_FILTER};
    public static final String[] FORM_DEFINITION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "formdefinition"};
    public static final String[] FORM_SCHEMA_MAPPING_COLLECTIONS = {"formschemamapping", DASHBOARD_TYPE_SERVICE};
    public static final String[] FORM_API_MAPPING_COLLECTIONS = {"formapimapping", DASHBOARD_TYPE_SERVICE};
    public static final String[] CROSS_SCHEMA_LINKAGE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE,
        CROSS_SCHEMA_LINKAGE_COLLECTION};
    public static final String[] EXTERNAL_API_AUTHENTICATION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE,
        "externalapiauthentication"};
    public static final String[] RESTRICTION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.RESTRICTION};
    public static final String[] COMPUTE_CONFIG_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, COMPUTE_CONFIG};
    public static final String[] API_SCHEMA_MAPPING_COLLECTIONS = {MAPPING, DASHBOARD_TYPE_SERVICE};
    public static final String[] ENTITY_INSTANCE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, ENTITY_INSTANCE};
    public static final String[] SSL_CERTIFICATE_COLLECTIONS = {"sslcertificate", DASHBOARD_TYPE_SERVICE};
    public static final String[] SEQUENCE_GENERATOR_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.SEQUENCE_GENERATOR};
    public static final String[] SMART_ANALYTICS_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, ANALYTICS_COLLECTION};
    public static final String[] EVALUATE_AND_UPDATE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, EVALUATE_AND_UPDATE};
    public static final String[] USER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "user"};
    public static final String[] EVALUATE_AND_FILTER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, EVALUATE_AND_FILTER};
    public static final String[] TRANSFORM_AND_TRANSLATE_COLLECTION = {DASHBOARD_TYPE_SERVICE,
        "transformAndTranslateConfig"};
    public static final String[] TRANSFORM_AND_TRANSLATE_XSLT_COLLECTION = {DASHBOARD_TYPE_SERVICE,
        "transformAndTranslateXslt"};
    public static final String[] TRANSLATOR_COLLECTIONS = {TRANSLATOR, DASHBOARD_TYPE_SERVICE};
    public static final String[] APPROVAL_COLLECTION = {DASHBOARD_TYPE_SERVICE, APPROVAL_SERVICE};
    public static final String[] PRINTER_REPORT_GROUP_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.PRINTER_REPORT_GROUP};
    public static final String[] DATA_PREPARATION = {DASHBOARD_TYPE_SERVICE, ML_MODEL_WORKSPACE_WIDGET_TYPE_DATA_PREPARATION};
    public static final String[] DATA_TREATMENT_AND_ANALYSIS = {DASHBOARD_TYPE_SERVICE, ML_MODEL_WORKSPACE_WIDGET_TYPE_DATA_TREATMENT};
    public static final String[] ML_MODEL_CONFIG = {DASHBOARD_TYPE_SERVICE, "mlmodelconfig"};
    public static final String[] ML_EXECUTION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, "mlexecution"};
    public static final String[] ML_WORKSPACE = {DASHBOARD_TYPE_SERVICE, "mlworkspace"};
    public static final String[] FORM_CONFIG_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BaseConstants.FORM_CONFIG};
    public static final String[] WIDGET_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, WIDGET};
    public static final String[] DATALOADER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, DATALOADER};
    public static final String[] MAPPING_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, MAPPING};

    /**
     * Spring boot admin server constants
     */
    public static final String ADMIN_SERVER_AUTHORIZATION = "Authorization";
    public static final String ADMIN_SERVER_ENDPOINT_ID = "id";
    public static final String ADMIN_SERVER_ENDPOINT_ID_LOGGERS = "loggers";
    public static final String ADMIN_SERVER_ENDPOINT_URL = "url";
    public static final String ADMIN_SERVER_INSTANCES = "instances";
    public static final String ADMIN_SERVER_ENDPOINTS = "endpoints";
    public static final String DEFAULT_LEVEL_INFO = "Info";
    public static final String SERVICES_RUNTIME = "runTimeServices";
    public static final String SERVICES_CONFIG = "configServices";
    public static final String APPLICATION_NAME = "name";
    public static final String CORE_APPLICATION_NAME = "Core-Service";
    public static final String SERVICES_INTEGRATION = "integrationServices";
    public static final String SERVICES_FLOWABLE = "flowableServices";
    public static final String SERVICES_DASHBOARD = "dashboardServices";
    public static final String SERVICES_MISCELLANEOUS = "miscellaneousServices";
    public static final String SERVICES_EXTENSION = "extensionServices";
    public static final String[] LOGGER_COLLECTION = {DASHBOARD_TYPE_SERVICE, "logger"};
    public static final String LOGGER_DOC_URI = "/ucbos/logger/servicesLogLevel";
    public static final String REQUEST_BODY_NULL = "{\"configuredLevel\": null}";
    public static final String INSTANCE_STATUS = "statusInfo";
    public static final String INSTANCE_STATUS_OFFLINE = "status=OFFLINE";
    public static final String RUNTIME_UPLOAD_SERVICE = "Upload Service";
    public static final String PACKAGE_TYPE_RUNTIME = "runtimePackage";
    public static final String PACKAGE_TYPE_INTEGRATION = "integrationPackage";
    public static final String PACKAGE_TYPE_FLOWABLE = "flowablePackage";
    public static final String PACKAGE_TYPE_DASHBOARD = "dashboardPackage";
    public static final String PACKAGE_TYPE_MISCELLANEOUS = "miscellaneous";
    public static final String PACKAGE_TYPE_CONFIG = "configPackage";
    public static final String PACKAGE_TYPE_EXTENSION = "extensionPackage";

    /**
     * Bulk update constants
     */

    public static final String BULK_UPDATE = "bulkUpdate";
    public static final String BULK_UPDATE_ELEMENTS = "bulkUpdateElements";

    public static final String BULK_UPDATE_DETAILS = "bulkUpdateDetails";
    public static final String PROCESSED_URIS = "processedUris";

    /**
     * System Entity Constants
     */
    public static final String ENTITY_DYNAMIC_QUERY_SERVICE = "Dynamic Query Service";
    public static final String ENTITY_EXPORT = "Export";
    public static final String ENTITY_LOOP = "Loop";
    public static final String ZPL_PAYLOAD = "ZPLPayload";
    public static final String DOCUMENT_PAYLOAD = "DocumentPayload";

    /**
     * Delegate Constants
     */
    public static final String BASE_FUNCTION_NAME = "baseFunctionName";
    public static final String SAVEACTION = "saveAction";
    public static final String TRANSFORM_AND_TRANSLATE_CONFIG_NAME = "transformAndTranslateConfigName";
    public static final String BASE_FUNCTION_DELEGATE = "baseFunctionDelegate";
    public static final String RULE_DELEGATE = "ruleDelegate";
    public static final String RULE_SET_DELEGATE = "ruleSetDelegate";
    public static final String RESTRICTION_DELEGATE = "restrictionDelegate";
    public static final String API_DELEGATE = "apiDelegate";
    public static final String CROSS_SCHEMA_LINKAGE_URIS = "crossSchemaLinkageUris";
    public static final String OCR_MODEL_DELEGATE = "ocrModelDelegate";

    /**
     * HTTP Error Code Constants
     */
    public static final String BAD_REQUEST = "Bad Request : The server did not understand the request";

    public static final String UNAUTHORIZED =
        "Unauthorized : Lacks valid authentication credentials for the target resource";

    public static final String FORBIDDEN = "Forbidden : Access is forbidden to the requested page";

    public static final String NOT_FOUND = "Not Found : The server can not find the requested page";

    public static final String METHOD_NOT_ALLOWED =
        "Method Not Allowed : The method specified in the request is not allowed";

    public static final String REQUEST_TIMEOUT =
        "Request Timeout : The request took longer than the server was prepared to wait";

    public static final String UNSUPPORTED_MEDIA_TYPE =
        "Unsupported Media Type : The server will not accept the request, because the mediatype is not supported";

    public static final String INTERNAL_SERVER_ERROR =
        "Internal Server Error : The request was not completed. The server met an unexpected condition";

    /**
     * HelpGuideMaster Constants
     */
    public static final String HELP_GUIDE_MASTER = "helpguidemaster";
    public static final String[] HELP_GUIDE_MASTER_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, HELP_GUIDE_MASTER};
    public static final String HELP_GUIDE_MASTER_PREFIX = "/ucbos/helpguidemaster/";
    public static final String COMPOSITION_TYPE = "Composition";
    public static final String BASE_TYPE = "Base";
    public static final String TOPIC_NAME = "topicName";
    public static final String NEW_TOPIC_NAME = "newTopicName";

    /**
     * Sanitize Data Constants
     */
    public static final String EMAIL_TEMPLATE = "emailtemplate";
    public static final String PRINTER_PROFILE = "printerProfile";
    public static final String SEQUENCE_GENERATOR = "sequencegenerator";

    /**
     * Operating User Constants
     */
    public static final String OPERATING_USER = "Operating User";
    public static final String[] OPERATING_USER_COLLECTIONS = {INTEGRATION_COLLECTION, OPERATING_USER};
    public static final String OPERATING_USER_PREFIX = "/integration/Operating User/";
    public static final List<String> EXCLUDE_USER_ELEMENTS = List.of("FirstName", "MiddleName", "LastName",
        "WorkEmail", "PreferredEmail", "WorkPhone", "PreferredPhone", "UserStatus", "AddressLine1", "City",
        "StateOrProvince", "Country", "ZipCode", "UserLocale", "UserTimeZone", "CreatedSourceType", "CreatedSource",
        "CreatedDateTime", "ModifiedSourceType", "ModifiedSource", "ModifiedDateTime");

    /**
     * Base Function Service Config Constants
     */
    public static final String PARAM_SET_CONFIG = "paramsetconfig";
    public static final String[] PARAM_SET_CONFIG_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, PARAM_SET_CONFIG};
    public static final String PARAM_SET_CONFIG_URI_PREFIX = "/ucbos/paramsetconfig/";
    public static final String PARAM_SET_CONFIG_NAME_XPATH = "/paramsetconfig/name";

    /**
     * Bulk Update Service Constants
     */
    public static final String BULK_UPDATE_DOCUMENTS = "UpdatedDocuments";
    public static final String BULK_UPDATE_FAILED_DOCUMENTS = "FailedDocuments";
    public static final String BULK_VALIDATION_FAILED_DOCUMENTS = "ValidationFailedDocuments";
    public static final String BULK_VALIDATION_PASSED_URIS = "validationPassedURIs";
    public static final String BULK_VALIDATION_INPUT_URIS = "inputUris";
    public static final int BULK_UPDATE_BATCH_SIZE_10K = 100000;
    public static final String BULK_UPDATE_STATUS_INIT = "Bulk Update Initiated";

    /**
     * Data Loader Constants
     */

    public static final String DATA_LOADER_NAME = "data_loader_name";

    public static final String DATA_LOADER_USER_NAME = "user_name";

    public static final String DATA_LOADER_COMPANY_CODE = "company_code";

    public static final String DATA_LOADER_JOB_TYPE = "job_type";

    public static final String DATA_LOADER_CRON_EXPRESSION = "cron_expression";

    public static final String DATA_LOADER_JOB_TYPE_ADD = "add";

    public static final String DATA_LOADER_JOB_TYPE_REMOVE = "remove";

    public static final String DATA_LOADER_JOB_TYPE_CHANGE = "change";

    public static final String DATA_LOADER_PREV_CRON_EXPRESSION = "previous_cron_expression";

    public static final String DATA_LOADER_NEW_CRON_EXPRESSION = "new_cron_expression";

    /**
     * Barcode Template Constants
     */
    public static final String BARCODE_TEMPLATE = "barcodetemplate";
    public static final String BARCODE_TEMPLATE_URI_PREFIX = "/ucbos/barcodetemplate/";
    public static final String[] BARCODE_TEMPLATE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, BARCODE_TEMPLATE};
    public static final String BARCODE_TEMPLATE_NAME_ELEMENT = "barcodeTemplateName";

    /**
     * Mapping Constants
     */
    public static final String SCHEMA_TO_SCHEMA_TYPE = "schema-schema";
    public static final String MAPPING_SOURCE_NAME_XPATH = "/mapping/sourceName";
    public static final String MAPPING_TARGET_NAME_XPATH = "/mapping/targetName";
    public static final String MAPPING_NAME_XPATH = "/mapping/name";
    public static final String OCR_TO_SCHEMA_TYPE = "ocr-schema";
    public static final String MISMATCHED_DATA_TYPE_MAP = "misMatchedDataTypeMap";
    public static final String[] YEAR_PATTERN = {"yyyymmdd", "yyyyddmm", "ddmmyyyy", "mmddyyyy", "yymmdd", "yyddmm",
        "ddmmyy", "mmddyy", "yyyymmddHHmmss", "yyyyddmmHHmmss", "ddmmyyyyHHmmss", "mmddyyyyHHmmss", "yymmddHHmmss",
        "yyddmmHHmmss", "ddmmyyHHmmss", "mmddyyHHmmss"};
    public static final String[] DATE_PATTERN = {"yyyymmd", "yyyydmm", "dmmyyyy", "mmdyyyy", "yymmd", "yydmm",
        "dmmyy", "mmdyy", "yyyymmdHHmmss", "yyyydmmHHmmss", "dmmyyyyHHmmss", "mmdyyyyHHmmss", "yymmdHHmmss",
        "yydmmHHmmss", "dmmyyHHmmss", "mmdyyHHmmss"};
    public static final String[] MONTH_PATTERN = {"yyyymdd", "yyyyddm", "ddmyyyy", "mddyyyy", "yymdd", "yyddm",
        "ddmyy", "mddyy", "yyyymddHHmmss", "yyyyddmHHmmss", "ddmyyyyHHmmss", "mddyyyyHHmmss", "yymddHHmmss",
        "yyddmHHmmss", "ddmyyHHmmss", "mddyyHHmmss"};
    public static final String[] DATE_MONTH_PATTERN = {"yyyymd", "yyyydm", "dmyyyy", "mdyyyy", "yymd", "yydm",
        "dmyy", "mdyy", "yyyymdHHmmss", "yyyydmHHmmss", "dmyyyyHHmmss", "mdyyyyHHmmss", "yymdHHmmss",
        "yydmHHmmss", "dmyyHHmmss", "mdyyHHmmss"};
    public static final String[] YEAR_PATTERN_WITHOUT_SECS = {"yyyymmddHHmm", "yyyyddmmHHmm", "mmddyyyyHHmm",
        "ddmmyyyyHHmm", "yymmddHHmm", "yyddmmHHmm", "mmddyyHHmm", "ddmmyyHHmm"};
    public static final String[] DATE_PATTERN_WITHOUT_SECS = {"yyyymmdHHmm", "yyyydmmHHmm", "mmdyyyyHHmm",
        "dmmyyyyHHmm", "yymmdHHmm", "yydmmHHmm", "mmdyyHHmm", "dmmyyHHmm"};
    public static final String[] MONTH_PATTERN_WITHOUT_SECS = {"yyyymddHHmm", "yyyyddmHHmm", "mddyyyyHHmm",
        "ddmyyyyHHmm", "yymddHHmm", "yyddmHHmm", "mddyyHHmm", "ddmyyHHmm"};
    public static final String[] DATE_MONTH_PATTERN_WITHOUT_SECS = {"yyyymdHHmm", "yyyydmHHmm", "mdyyyyHHmm",
        "dmyyyyHHmm", "yymdHHmm", "yydmHHmm", "mdyyHHmm", "dmyyHHmm"};
    public static final String INTEGER_TO_DATE = "integer_date";
    public static final String INTEGER_TO_DATETIME = "integer_datetime";
    public static final String DATE_TO_INTEGER = "date_integer";
    public static final String DATETIME_TO_INTEGER = "datetime_integer";
    public static final String PATTERN = "pattern";
    public static final String CHARACTER_SINGLE_QUOTE_ESCAPE_CHARACTER = "&apos;";

    /**
     * Model Scheduler History Constants
     */
    public static final String MODEL_SCHEDULER_HISTORY_WORKSPACE_NAME_XPATH = "/ModelSchedulerHistory/workspaceName";
    public static final String MODEL_SCHEDULER_HISTORY_MODEL_NAME_XPATH = "/ModelSchedulerHistory/modelName";
    public static final String UB_SORT_ASCENDING_ORDER_VALUE = "1";
    public static final String UB_SORT_DESCENDING_ORDER_VALUE = "-1";
    public static final String ASCENDING_ORDER = "ascending";
    public static final String DESCENDING_ORDER = "descending";
    public static final String MODEL_START_DATE_TIME_VALUE = "modelStartDateTime";
    public static final String MODEL_END_DATE_TIME_VALUE = "modelEndDateTime";

    /**
     * QUARTZ Scheduler Constants
     */
    public static final String SCHEDULER_JOB_NAME = "schedulerJobName";
    public static final String SCHEDULER_GROUP_NAME = "groupName";
    public static final String ARCHIVED_DATE_TIME = "archiveDateTime";
    public static final String PURGE_DATE_TIME = "purgeDateTime";

    /**
     * QUARTZ Instance Configuration Constants
     */
    public static final String QUARTZ_INSTANCE_NAME = "org.quartz.scheduler.instanceName";
    public static final String QUARTZ_INSTANCE_ID = "org.quartz.scheduler.instanceId";

    /**
     * QUARTZ Thread Pool Configuration Constants
     */
    public static final String QUARTZ_THREAD_POOL_CLASS = "org.quartz.threadPool.class";
    public static final String QUARTZ_THREAD_COUNT = "org.quartz.threadPool.threadCount";
    public static final String QUARTZ_THREAD_PRIORITY = "org.quartz.threadPool.threadPriority";

    /**
     * QUARTZ Job Store Configuration Constants
     */
    public static final String QUARTZ_JOB_STORE_CLASS = "org.quartz.jobStore.class";
    public static final String QUARTZ_JOB_STORE_DELEGATE_CLASS = "org.quartz.jobStore.driverDelegateClass";
    public static final String QUARTZ_JOB_STORE_DATASOURCE = "org.quartz.jobStore.dataSource";
    public static final String QUARTZ_JOB_STORE_PREFIX = "org.quartz.jobStore.tablePrefix";
    public static final String QUARTZ_JOB_STORE_IS_CLUSTERED = "org.quartz.jobStore.isClustered";
    public static final String QUARTZ_JOB_STORE_CLUSTER_CHECK_INTERVAL = "org.quartz.jobStore.clusterCheckinInterval";
    public static final String QUARTZ_JOB_STORE_MISS_FIRE_THRESHOLD = "org.quartz.jobStore.misfireThreshold";
    public static final String QUARTZ_JOB_STORE_USE_PROPERTIES = "org.quartz.jobStore.useProperties";

    /**
     * QUARTZ MySQL Database Connection Configuration Constants
     */
    public static final String QUARTZ_DATASOURCE_DRIVER = "org.quartz.dataSource.quartzDataSource.driver";
    public static final String QUARTZ_DATASOURCE_URL = "org.quartz.dataSource.quartzDataSource.URL";
    public static final String QUARTZ_DATASOURCE_USER = "org.quartz.dataSource.quartzDataSource.user";
    public static final String QUARTZ_DATASOURCE_PASSWORD = "org.quartz.dataSource.quartzDataSource.password";
    public static final String QUARTZ_DATASOURCE_MAX_CONNECTIONS =
        "org.quartz.dataSource.quartzDataSource.maxConnections";
    public static final String QUARTZ_DATASOURCE_SKIP_UPDATE_CHECK = "org.quartz.scheduler.skipUpdateCheck";
    public static final String QUARTZ_SCHEDULER_INSTANCE_AUTO_STARTUP = "org.quartz.scheduler.instanceAutoStartup";
    public static final String QUARTZ_DATASOURCE_PROIVDER = "org.quartz.dataSource.quartzDataSource.provider";
    public static final String ARCHIVE_DATE_TIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss";
    public static final String[] ARCHIVE_PURGE_HISTORY_COLLECTIONS = {ARCHIVE_PURGE_HISTORY, DASHBOARD_TYPE_SERVICE};
    public static final String ARCHIVE_PURGE_NEXT_EXECUTION_FORMAT = "EEE dd MMM yyyy HH:mm:ss a";
    public static final String ARCHIVE_PURGE_PARTIAL_SUCCESS_STATUS = "Partial Success";
    public static final String ARCHIVE_PURGE_FAIL_MESSAGE =
        "Failed to process archive purge job, Please contact the support team.";

    /**
     * Server Side Validation Constants
     */
    public static final String REQUEST_PARAM_OR_PATH_VAR_PATTERN = "^[a-zA-Z0-9]*([_,. /-]*[a-zA-Z0-9]+)*$";
    public static final String[] SQL_VALIDATION_PATTERN = {"(?i)(" +
        "(\\bEXPLAIN\\b\\s+(\\bEXTENDED\\b\\s+)?(\\bFORMAT=JSON\\b\\s+)?(\\bANALYZE\\b\\s+)?)?" +
        "(?!\\bSELECT\\b\\s*[=:_\\-?+;$@#%&<><=|^~>=,]+)" +
        "(?!\\bSELECT\\b(\\s*|.+\\s*,\\s*)\\bFROM\\b)" +
        "\\bSELECT\\b\\s*([^:~]+)\\s*\\bFROM\\b\\s*(.+)(\\s+\\bWHERE\\b\\s+.+)?)",
        "(?i)(\\bSELECT\\b\\s+\\b(DISTINCT|ALL|CASE)\\b\\s+.+\\s*\\bFROM\\b\\s*(.+)(\\s+\\bWHERE\\b\\s+.+)?)",
        "(?i)(\\bSELECT\\b\\s+\\b(DATABASE|USER)\\b\\s*\\(\\)\\s*;?)",
        "(?i)(\\bSELECT\\b(\\s+|\\s*\\(\\s*)\\bSLEEP\\s*\\(\\s*(\\s*\\d+(\\.\\d+\\s*)?)\\s*\\)(\\)+)*)",
        "(?i)(\\bINSERT\\b\\s+\\bINTO\\b\\s+([a-zA-Z0-9_]+)(\\s*\\([a-zA-Z0-9_,\\s]+\\))?\\s*\\bVALUES\\b\\s*\\(.+\\))",
        "(?i)(\\bINSERT\\b\\s+\\bINTO\\b\\s+([a-zA-Z0-9_]+)\\s*\\bVALUES\\b\\s*\\(.+\\))",
        "(?i)(\\bINSERT\\b\\s+\\bINTO\\b\\s+([a-zA-Z0-9_]+)\\s*\\bSELECT\\b\\s*\\*\\s*\\bFROM\\b\\s*([a-zA-Z0-9_]+)"
            + "(\\s*\\bWHERE\\b\\s*.+)?)",
        "(?i)(\\bINSERT\\b\\s+\\bINTO\\b\\s+([a-zA-Z0-9_]+)(\\s*\\([a-zA-Z0-9_,\\s]+\\))?\\s*\\bSELECT\\b\\s*("
            + "[a-zA-Z0-9_,\\s]+)\\s*\\bFROM\\b\\s*([a-zA-Z0-9_]+)(\\s*\\bWHERE\\b\\s*.+)?)",
        // "(?i)(\\bUPDATE\\b\\s+([a-zA-Z0-9_]+\\.[a-zA-Z0-9_]+|[a-zA-Z0-9_]+)(?:\\s+(\\bAS\\b\\s+)*[a-zA-Z0-9_]+)?" +
        // "\\s+\\bSET\\b\\s*)",
        // "(?i)(\\bUPDATE\\b\\s+(([a-zA-Z0-9_]+\\.[a-zA-Z0-9_]+)|[a-zA-Z0-9_]+)(?:\\s+(\\bAS\\b\\s+)*[a-zA-Z0-9_]+)?" +
        // "\\s+(\\bJOIN\\b\\s+(([a-zA-Z0-9_]+\\.[a-zA-Z0-9_]+)|[a-zA-Z0-9_]+)(?:\\s+(\\bAS\\b\\s+)*[a-zA-Z0-9_]+)?" +
        // "\\s+\\bON\\b\\s+([^:~#]+))*\\s+\\bSET\\b\\s*)",
        "(?i)((?!\\bUPDATE\\b\\s*[=:_\\-?+;$@#%&<><=|^~>=,]+)(?!\\bUPDATE\\b.+\\s*,\\s*\\bSET\\b)" +
            "\\bUPDATE\\b\\s*[^:~]+\\s*\\bSET\\b\\s+)",
        "(?i)(\\bDELETE\\b\\s*\\bFROM\\b\\s*(.+))",
        "(?i)(\\bTRUNCATE TABLE\\b\\s*)",
        "(?i)(\\bCREATE\\b\\s+\\b(DATABASE|TABLE|INDEX|UNIQUE INDEX|VIEW|TEMPORARY TABLE|PROCEDURE|TRIGGER|SCHEMA|FULLTEXT"
            + " INDEX|FUNCTION)\\b\\s*([a-zA-Z0-9_]+)(\\s+(.+))?)",
        "(?i)(\\bCREATE\\b\\s+\\bUSER\\b\\s+['\"]([a-zA-Z0-9_$#@.-]+)['\"]@['\"]([a-zA-Z0-9.%-]+)['\"]\\s+\\bIDENTIFIED\\b\\s+" +
            "\\bBY\\b\\s+['\"]([^'\"]+)['\"])",
        "(?i)(\\bCREATE\\b\\s+\\bSPATIAL\\b\\s+\\bINDEX\\b\\s*)",
        "(?i)(\\bDROP\\b\\s+\\b(DATABASE|TABLE|INDEX|VIEW|USER|PROCEDURE|FUNCTION|TRIGGER|SCHEMA|ROLE)\\b\\s*)",
        "(?i)(\\b(ALTER|RENAME|TRUNCATE|REPAIR)\\b\\s+\\bTABLE\\b\\s*)",
        "(?i)(\\bALTER\\b\\s+\\b(DATABASE|USER)\\b\\s*)",
        "(?i)(\\b(GRANT|REVOKE)\\b\\s+\\b(ALL\\s+PRIVILEGES|SELECT(\\()?|INSERT|UPDATE(\\()?|DELETE|CREATE|DROP|ALTER|INDEX|" +
            "REFERENCES|TRIGGER|EXECUTE|CREATE\\s+USER|SHOW\\s+DATABASES|USAGE|RELOAD|SHUTDOWN|PROCESS|FILE|SUPER" +
            "|CREATE TEMPORARY TABLES|LOCK TABLES|REPLICATION SLAVE|REPLICATION CLIENT|CREATE VIEW|SHOW VIEW|" +
            "CREATE ROUTINE|ALTER ROUTINE|EVENT|CREATE TABLESPACE|CREATE ROLE|DROP ROLE)\\b(,)?\\s+)",
        "(?i)(\\bREVOKE\\b\\s+\\bGRANT\\b\\s+\\bOPTION\\b\\s+\\bON\\b\\s+)",
        "(?i)((\\bSET\\s+TRANSACTION\\b\\s+(\\bISOLATION\\s+LEVEL\\b\\s+\\b(READ\\s+UNCOMMITTED|READ\\s+COMMITTED|REPEATABLE\\s+" +
            "READ|SERIALIZABLE)\\b)|\\b(READ\\s+WRITE|READ\\s+ONLY)\\b\\s*;?))",
        "(?i)(\\b(OPTIMIZE|ANALYZE|CHECK)\\b\\s+\\bTABLE\\b\\s+[a-zA-Z0-9_]+(\\s*,\\s*[a-zA-Z0-9_]+)*;?)",
        "(?i)(\\bSHOW\\b\\s+\\b(INDEX|COLUMNS|INDEXES)\\b\\s+\\bFROM\\b\\s+([a-zA-Z0-9_]+)\\s*)",
        "(?i)(\\bSHOW\\b\\s+\\bGRANTS\\b\\s+\\bFOR\\b\\s+(CURRENT_USER\\(\\)|(['\"][a-zA-Z0-9_$#@.-]+(?:" +
            "['\"]@['\"][a-zA-Z0-9.%-]+)['\"]));?)",
        "(?i)(\\bSHOW\\b\\s+\\b(FUNCTION|PROCEDURE|TABLE)\\b\\s+\\bSTATUS\\b\\s*(\\s*\\bWHERE\\b\\s+.*)?\\s*;?)",
        "(?i)(\\bSHOW\\b\\s+\\b(DATABASES|TABLES|TABLE\\s+STATUS|VARIABLES|STATUS|USER|CHARACTER\\s+SET|COLLATION|" +
            "PROCESSLIST|GLOBAL VARIABLES|SESSION VARIABLES|EVENTS)\\b\\s*;?)",
        "(?i)(\\bSHOW\\b\\s+\\bCREATE\\b\\s+\\bTABLE\\b\\s*)",
        "(?i)(\\bFLUSH\\b\\s+\\bPRIVILEGES\\b\\s*;?)",
        "(?i)(\\bSET\\b\\s+PASSWORD\\s+FOR\\s+'([a-zA-Z0-9_$#@.-]+)'@'([a-zA-Z0-9%._-]+)'\\s*=\\s*'([^']+)';?)",
        "(?i)(\\bSET\\b\\s+\\bGLOBAL\\b\\s+\\blocal_infile\\b\\s*=\\s*1;?)",
        "(?i)(\\b(LOCK|UNLOCK)\\b\\s+\\bTABLES\\b\\s*)",
        "(?i)(\\bLOAD\\b\\s+\\bDATA\\b\\s+\\b(INFILE|LOCAL\\s+INFILE)\\b\\s+['\"]([^'\"]+)['\"]\\s+\\bINTO\\b\\s+" +
            "\\bTABLE\\b\\s+([a-zA-Z0-9_]+)\\s*;?)",
        "(?i)(\\bREPLACE\\b\\s+\\bINTO\\b\\s+\\w+\\s+\\([a-zA-Z0-9_,\\s]+\\)\\s+" +
            "\\bVALUES\\b\\s*\\(.+\\)\\s*;?)",
        "(?i)(\\bPREPARE\\b\\s+\\w+\\s+\\bFROM\\b\\s+['\"](.*?)['\"]\\s*;?)",
        "(?i)(\\bDEALLOCATE\\b\\s+\\bPREPARE\\b\\s+\\w+\\s*;?)"
    };
    public static final String INPUT_PATTERN = "^[a-zA-Z0-9]*([_,. /\\-#@:+%&\\[\\]\\$]*[a-zA-Z0-9]*)*$" +
        "|^.*\\.(jpg|jpeg|png|gif|bmp|webp|tiff|tif|svg|heic|avif)$";
    public static final String DATE_TIME_PATTERN = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}(\\.\\d{1,3})?(Z)?$";
    public static final String FILTER_VALUE = "filterValue";
    public static final String SORT_ORDER = "sortOrder";
    public static final String SORT_FIELD = "sortField";
    public static final String SORT_ORDER_PATTERN = "^(-?[01]|ascending|descending)$";
    public static final String ASSET_NAME = "assetName";
    public static final String XML_CONTENT = "contents";
    public static final String EXCLUDE_BASE64 = "data:application/";
    public static final String FILE = "file";

    /**
     * Composition Recaster Constants
     */
    public static final String PARENT_GROUP_NAME = "previousUserGroupName";
    public static final String RECAST_EXPORT_QUEUE_SUFFIX = "_Composition_Recaster_Export_Queue";
    public static final String CR_TRANSFORM_AND_TRANSLATE = "Transform And Translate";
    public static final String CR_SCHEMA = "Schema";
    public static final String CR_DYNAMIC_FETCH = "Dynamic Fetch";
    public static final String CR_EVALUATE_AND_UPDATE = "Evaluate And Update";
    public static final String CR_DYNAMIC_QUERY = "Dynamic Query";
    public static final String CR_EVALUATE_AND_FILTER = "Evaluate And Filter";
    public static final String CR_MASTER_PLANNER_SERVICE = "Master Planner Service";
    public static final String CR_RULE = "Rule";
    public static final String CR_RULE_SET = "RuleSet";
    public static final String CR_MAPPING = "Mapping";
    public static final String CR_RESTRICTION = "Restriction";
    public static final String CR_PARAM_SET_CONFIG = "ParamSet Config";
    public static final String CR_EMAIL_TEMPLATE = "Email Template";
    public static final String CR_API_DEFINITION = "API Definition";
    public static final String CR_FORM_CONFIG = "Form Config";
    public static final String CR_PRINTER_PROFILE = "Printer Profile";
    public static final String CR_CROSS_SCHEMA_LINK = "Cross Schema Link";
    public static final String CR_SCHEMA_VIEW = "Schema View";
    public static final String CR_SMART_ANALYTICS = "Smart Analytics";
    public static final String CR_TRANSLATOR = "Translator Service";
    public static final String CR_UPLOAD_FORM_BUILDER = "Upload Form Builder";
    public static final String CR_WIDGET = "Widget";
    public static final String CR_ANALYZE = "Analyze";
    public static final String CR_BARCODE_TEMPLATE = "Barcode Template";
    public static final String CR_HIERARCHY = "Hierarchy";
    public static final String CR_USER_GROUP = "User Group";
    public static final String CR_DASHBOARD_DETAIL = "Dashboard Detail";
    public static final String CR_ENTITY = "Entity";
    public static final String CR_ENTITY_INSTANCE = "Entity Instance";
    public static final String CR_WORKFLOW = "Workflow";
    public static final String CR_WORKFLOW_NODE = "Workflow Node";
    public static final String CR_START = "start";
    public static final String CR_END = "end";
    public static final String CR_APPROVAL = "Approval";
    public static final String CR_EXPORT = "Export";
    public static final String CR_PREDICT = "Predict";
    public static final String CR_OCR_MODEL = "OCR Model";
    public static final String CR_SUB_PROCESS = "Sub-Process";
    public static final String CR_DATA_SERVICE = "Data Service";
    public static final String CR_PRINT_PROFILE = "Print Profile";
    public static final String CR_WIDGETS = "Widgets";
    public static final String CR_USER_GROUPS = "User Groups";
    public static final String CR_PRINTER_REPORT_GROUP = "Printer Report Group";
    public static final String CR_REPORT_PROFILE = "Report Profile";
    public static final String CR_FUNCTION = "Function";
    public static final String CR_FULL_CREATE_FULL_REPLACE = "Full Create Full Replace";
    public static final String CR_FULL_CREATE_PARTIAL_UPDATE = "Full Create Partial Update";
    public static final String CR_FULL_DELETE = "Full Delete";
    public static final String CR_LOOP = "Loop";
    public static final String CR_UPLOAD_SERVICE = "Upload Service";
    public static final String CR_TASK_MANAGER_SERVICE = "Task Manager Service";
    public static final String CR_REPORT_SERVICE = "Report Service";
    public static final String CR_PRINT_SERVICE = "Print Service";
    public static final String CR_INVENTORY_SERVICE = "Inventory Service";
    public static final String CR_SCHEDULING_SERVICE = "Scheduling Service";
    public static final String CR_COPY_WITH_DETAIL = "Copy With Detail";
    public static final String CR_ENDPOINT = "Endpoint";
    public static final String MODULE_CODE_VALUES = "moduleCodeValues";
    public static final String MODULE_BASED_SERVICE_CODE_VALUES = "moduleBasedServiceCodeValues";
    public static final String MODULE_SERVICE_USERGROUPS = "moduleServiceAndUserGroups";
    public static final String CR_BUTTONS = "Buttons";
    public static final String CR_SCHEMAS = "Schemas";
    public static final String CR_DYNAMIC_QUERIES = "Dynamic Queries";
    public static final String CR_RULES = "Rules";
    public static final String CR_COLON = " : ";
    public static final String CR_HYPHEN = " - ";
    public static final String CR_GRAPH_SERVICE = "Graph Service";
    public static final String CR_CALENDAR_SERVICE = "Calendar Service";
    public static final String CR_CROSS_SCHEMA_REFERENCE = "Cross Schema Reference";
    public static final String CR_ROLE = "Role";
    public static final String CR_USER = "User";
    public static final String CR_RS = "rs";
    public static final String CR_RESET = "Reset";
    public static final String CR_EXIT = "Exit";
    public static final String CR_FORM_FIELDS = "Form Fields";
    public static final String CR_QUERY_WIDGET = "Query Widget";
    public static final String CR_SCHEMA_TABLE = "Schema Table";
    public static final String CR_PRE_FILL_ACTION = "Pre Fill";
    public static final String CR_POST_FILL_ACTION = "Post Fill";
    public static final String CR_AUDIT_FILTER = "Audit Filter";
    public static final String CR_FORM_WIDGET_QUERY = "Form Widget Query";
    public static final String COMPOSING_RECASTER = "compositionrecaster";
    public static final String CR_PREFIX = "/ucbos/compositionrecaster/";
    public static final String[] CR_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, COMPOSING_RECASTER};
    public static final String CR_STATUS_COMPLETED = "Completed";
    public static final String CR_STATUS_IN_PROGRESS = "InProgress";
    public static final String CR_STATUS_EXPIRED = "Expired";
    public static final String CR_STATUS_FAILED = "Failed";
    public static final String RECAST_EXPORT_CONFIG = "recastExportConfig";
    public static final String SPECIFIC_COMPOSITION_CODE_VALUE = "specificCompositionCodeValue";
    public static final String CR_COMPUTE = "Compute";
    public static final String CR_UNUF = "UNUF";
    public static final String CR_STATUS_DRAFT = "Draft";
    public static final String CR_DATA_SERVICE_FILTER = "Data Service Filter";
    public static final String CR_UB_FILTER_FILTER_NAME_PATH = "/filter/filterName";
    public static final String CR_UB_FILTER_URI_PREFIX = "/ucbos/filter/";
    public static final String CR_FILTER = "Filter";
    public static final String CR_SOAP_DEFINITION = "SOAP Definition";
    public static final String CR_EXTERNAL_SYSTEM = "External System";
    public static final String CR_SEQUENCE_GENERATOR = "Sequence Generator";
    public static final String CR_DATETIME_FORMAT = "yyyy-MM-dd h:mm:ss a";
    public static final String CR_SPACE_TO_SPACE = " to ";
    public static final String CR_EXTERNAL_API_AUTHENTICATION = "External API Authentication";
    public static final String CR_EXPORT_COMPLETED = "Export completed successfully for file - ";
    public static final String CR_EXPORT_FAILED_TO_COMPLETE = "Export failed to complete for file - ";
    public static final String CR_NOTIFICATION_TYPE = "RecastExport";
    public static final String CR_RECAST_TREE = "RecastTree";
    public static final String CR_DATA_OUTPUT = "DataOutput";
    public static final String CR_TARGET_COMPANY_CODE = "targetCompanyCode";
    public static final String CR_SOURCE_COMPANY = "sourceCompany";
    public static final String CR_SOURCE_ENVIRONMENT = "sourceEnvironment";
    public static final String CR_FILE_NAME = "fileName";
    public static final String CR_EXPORT_DATE_TIME = "exportDateTime";
    public static final String CR_EXPIRY_DATE_TIME = "expiryDateTime";
    public static final String CR_EXPORT_ID = "exportID";
    public static final String CR_COMPOSITION_RECASTER = "Composition Recaster";
    public static final String CR_DOT_JSON = ".json";
    public static final String CR_DOT_ZIP = ".zip";
    public static final String CR_SPECIFIC_COMPOSITION = "Specific Compositions";
    public static final String CR_SC_CROSS_SCHEMA_LINK = "crossschemalink";
    public static final String CR_SC_SCHEMA_CONFIG = "schema";
    public static final String CR_SC_USER_CONFIG = "user";
    public static final String CR_SC_FORM_CONFIG = "formconfig";
    public static final String CR_SC_ENDPOINT = "endpoint";
    public static final String CR_SC_WORKFLOWS = "workflows";
    public static final String CR_SC_ENTITY = "entity";
    public static final String CR_SC_MASTER_PLANNER_CONFIG = "masterplannerconfig";
    public static final String CR_INFO_S3_FOLDER_NAME = "composition_recaster_info";
    public static final String CR_S3_FOLDER_NAME = "composition_recaster";
    public static final String CR_CONFIG_TREE = "config_tree";
    public static final String CR_CONFIG_DATA = "config_data";
    public static final String CR_MISSING_CONFIGS = "Missing Configs";
    public static final String CR_EXPORT_DATA_TREE = "ExportDataTree";
    public static final String CR_MODULE_TREE = "Module";
    public static final String CR_MODULE = "module";
    public static final String CR_SERVICE_TREE = "Service";
    public static final String CR_IMPORT = "compositionrecasterimport";
    public static final String CR_IMPORT_PREFIX = "/ucbos/compositionrecasterimport/";
    public static final String[] CR_IMPORT_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, CR_IMPORT};
    public static final String CR_JOB_NAME = "compositionRecasterJobName";
    public static final String CR_MODULE_ASSETS = "Module Assets";
    public static final String CR_SERVICE_ASSETS = "Service Assets";
    public static final String CR_ASSETS = "compositionrecasterassets";
    public static final String[] CR_ASSET_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, CR_ASSETS};
    public static final String CR_VALUE_MAP = "valueMap";
    public static final String CR_SUMMARY_JSON = "summary.json";
    public static final String CR_ASSET_JSON = "asset.json";
    public static final String CR_ACTION_BUTTON = "Action Button";
    public static final String CR_ASSET = "asset";
    public static final String CR_SERVICE_NAME = "serviceName";
    public static final String CR_MODULE_NAME = "moduleName";
    public static final String CR_EXPORT_TYPE = "exportType";
    public static final String CR_DOT_PARQUET = ".parquet";
    public static final String CR_IMPORT_CONFIG = "recastImportConfig";
    public static final String CR_IMPORT_QUEUE = "_Composition_Recaster_Import_Queue";
    public static final String CR_CREATE_ACTION = "Create";
    public static final String CR_MERGE_NO_DELETE_ACTION = "Merge No Delete";
    public static final String CR_REPLACE_ACTION = "Replace";
    public static final String CR_DELETE_ACTION = "delete";
    public static final String CR_NO_ACTION = "No Action";
    public static final String CR_MODULE_COMPOSITIONS = "Module Compositions";
    public static final String CR_MODIFIED = "Modified";
    public static final String CR_SELECTED_CONFIGS = "selectedSpecificConfigs";
    public static final String CR_ACTION_CONFIG = "Action Config";
    public static final String CR_FILE_NAME_DATETIME_FORMAT = "MMM-dd-yyyy HH:mm";
    public static final String CR_DATETIME_FORMAT_Z = "Z";
    public static final String CR_SPECIFIC_SERVICES_TREE_LIST = "/specificServicesTreeList";
    public static final String CR_MODULES_TREE_LIST = "/modulesTreeList";
    public static final String CR_IMPORT_DATA = "/importData";
    public static final String CR_IMPORT_STATUS = "importStatus";
    public static final String CR_INITIATED = "Initiated";
    public static final String CR_IMPORT_FUNCTION = "Import";
    public static final String CR_NODE = "Node";
    public static final String CR_ATTACHEMENT_FIELD = "attachmentFields";
    public static final String CR_DATETIME_CONFIG = "dateTimeConfigs";
    public static final String CR_AUDIT_CONFIG = "Audit Config";
    public static final String CR_SEQUENCE_CONFIG = "Sequence Configs";
    public static final String CR_CONTACT_DETAILS = "contactDetails";
    public static final String CR_LINKAGE = "linkage";
    public static final String CR_LOCATION_CONFIG = "locationConfig";
    public static final String CR_FIELD_OF_INTEREST = "fieldOfInterest";
    public static final String CR_UNIQUE_IDENTIFIER = "uniqueIdentifier";
    public static final String CR_BASE_COMPANY = "UCB01";
    public static final String CR_EXPORT_CONFIG = "exportconfig";
    public static final String CR_FORM_SCREEN = "Form Screen";
    public static final String CR_FORM_SCREENS = "Form Screens";
    public static final String CR_CURRENT_DATA = "/currentData";
    public static final String CR_EMPTY_JSON = "[]";
    public static final String CR_HEADER = "header";
    public static final String CR_BUTTON_ACTION = "actionButton";
    public static final String CR_DATAOUTPUT = "/DataOutput";
    public static final String CR_CONFIG_DATA_MAP = "/configDataMap";
    public static final String CR_USER_MODULES = "usermodules";
    public static final String CR_USER_SERVICE = "userservices";
    public static final String CR_ELEMENTS = "Elements";
    public static final String CR_ELEMENT = "Element";
    public static final String CR_LOCATION = "Location";
    public static final String CR_ORIGIN_LOCATION = "Origin Location";
    public static final String CR_CURRENT_LOCATION = "Current Location";
    public static final String CR_DESTINATION_LOCATION = "Destination Location";
    public static final String CR_NEXT_STOP_LOCATION = "Next Stop Location";
    public static final String CR_CONTACT_CONFIG = "Contact";
    public static final String CR_LINKAGE_CONFIG = "Linkage";
    public static final String CR_DATE_TIME_CONFIG = "Date Time";
    public static final String CR_ATTACHMENT_CONFIG = "Attachments";
    public static final String CR_IDENTIFIERS = "Identifiers";
    public static final String CR_FOI_ELEMENTS = "FOI Elements";
    public static final String CR_FOI = "Field Of Interest";
    public static final String CR_UNIQUE_IDS = "Unique Identifiers";
    public static final String CR_UNIQUE_ID = "Unique Identifier";
    public static final String CR_SCHEMA_IDENTIFIER = "Schema identifier";
    public static final String CR_VIEW_CONFIGS = "View Configs";
    public static final String CR_HIERARCHY_TREE = "Hierarchy Tree";
    public static final String CR_SOURCE_SCHEMA_CONFIG = "Source Schema Config";
    public static final String CR_TARGET_SCHEMA_CONFIG = "Target Schema Config";
    public static final String CR_SERVICE_ACTION_DETAIL = "Service Action Detail";
    public static final String CR_IMPORT_URI_PREFIX = "/ucbos/compositionrecasterimport/";
    public static final String CR_NEW_ACTION_CONFIG = "New Action";
    public static final String CR_ADD_TO_ACTION_CONFIG = "Add To Action";
    public static final String CR_SAVE_ACTION_CONFIG = "Save Action";
    public static final String CR_SCHEMA_CONFIG = "Schema Config";
    public static final String CR_NAVIGATION_DETAILS = "Navigation Details";
    public static final String CR_VIEW_CONFIG = "View Config";
    public static final String CR_SOURCE_TREE_SUFFIX = "/sourceTree";
    public static final String CR_TARGET_TREE_SUFFIX = "/targetTree";
    public static final String CR_TABLE_VIEW = "Table View";
    public static final String CR_INSTANCE_SERVICE = "Instance Service";
    public static final String CR_DYNAMIC_FORM = "Dynamic Form";
    public static final String CR_ENTITY_ATTRIBUTE = "Entity Attribute";
    public static final String CR_AUDIT_WIDGET = "Audit Widget";
    public static final String CR_MULTI_WIDGET = "Multi Widget";
    public static final String CR_SERVICE_WIDGET = "Service Widget";
    public static final String CR_SMART_PLANNING_WIDGET = "Smart Planning Widget";
    public static final String CR_REST_WIDGET = "Rest Widget";
    public static final String CR_WORLD_MAP_WIDGET = "World Map Widget";
    public static final String CR_CROSS_REFERENCE_SERVICE = "Cross Reference Service";
    public static final String CR_NEW = "new";
    public static final String CR_IMPORT_FAILED_TO_COMPLETE = "Import failed to complete for file - ";
    public static final String CR_IMPORT_COMPLETED = "Import completed successfully for file - ";
    public static final String CR_INCOMING_TREE = "incomingTree";
    public static final String CR_EXISTING_TREE = "existingTree";
    public static final String CR_INCOMING_TREE_DATA = "incomingTreeData";
    public static final String CR_SERVICES = "Services";
    public static final String CR_REPLACE = "replace";
    public static final String CR_YES = "Yes";
    public static final String CR_NO = "No";
    public static final String CR_TYPE_MODIFIED = "modified";
    public static final String CR_TYPE_NEW = "new";
    public static final String CR_ROLLBACK_ACTION = "rollback";
    public static final String CR_IMPORT_TREES = "compositionrecastertrees";
    public static final String CR_EMPTY_RESULT = "{}";
    public static final String CR_IMPORT_ERRORS = "compositionrecastererrors";
    public static final String CR_ROLLBACK_MAP = "rollbackMap";
    public static final String CR_SUMMARY_TREE_DATA = "summaryTreeData";
    public static final String CR_MODULE_SERVICE_CODE = "moduleOrServiceCode";
    public static final String CR_TARGET_ID = "TargetId";
    public static final String CR_SCHEMA_FORM_MAPPING_NAME = "schemaFormMappingName";
    public static final String CR_FORM_SCHEMA_MAPPING_NAME = "formSchemaMappingName";
    public static final String CR_BACKUP_PREFIX = "/ucbos/databackup/";
    public static final String CR_ROLLBACK_MAP_URI_PREFIX = "/ucbos/compositionrecasterimport/rollbackmap/";
    public static final String[] CR_TREE_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, CR_IMPORT_TREES};
    public static final String[] CR_ERROR_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, CR_IMPORT_ERRORS};
    public static final String[] CR_BACKUP_COLLECTIONS = {"backup", CR_IMPORT};
    public static final String[] CR_ROLLBACK_COLLECTIONS = {CR_ROLLBACK_ACTION, CR_IMPORT};

    public static final Map<String, String> CR_SERVICE_CODE_MAP = Map.of(BaseConstants.SCHEMA_CONSTANT,
        BaseConstants.CR_SCHEMA, BaseConstants.MAPPING, BaseConstants.CR_MAPPING, BaseConstants.ENTITY_CONSTANT,
        BaseConstants.CR_ENTITY, BaseConstants.CR_SC_CROSS_SCHEMA_LINK, BaseConstants.CR_CROSS_SCHEMA_LINK,
        BaseConstants.FORM_CONFIG, BaseConstants.CR_FORM_CONFIG, BaseConstants.CR_SC_WORKFLOWS,
        BaseConstants.CR_WORKFLOW, BaseConstants.MASTER_PLANNER_CONFIG, BaseConstants.CR_MASTER_PLANNER_SERVICE,
        BaseConstants.ENDPOINT, BaseConstants.CR_ENDPOINT);

    public static final Map<String, String> CR_ROLLBACK_LOOKUP = Map.of(
        BaseConstants.CR_CREATE_ACTION, BaseConstants.CR_DELETE_ACTION,
        BaseConstants.CR_DELETE_ACTION, BaseConstants.CR_CREATE_ACTION,
        BaseConstants.CR_MERGE_NO_DELETE_ACTION, BaseConstants.CR_REPLACE_ACTION,
        BaseConstants.CR_REPLACE_ACTION, BaseConstants.CR_REPLACE_ACTION
    );

    public static final List<String> EXCLUDE_TYPES = List.of(BaseConstants.CR_HEADER, BaseConstants.CR_BUTTONS,
        BaseConstants.CR_TABLE_VIEW, BaseConstants.CR_VIEW_CONFIGS, BaseConstants.CR_SOURCE_SCHEMA_CONFIG,
        BaseConstants.CR_TARGET_SCHEMA_CONFIG
    );

    public static final List<String> PREFERRED_SERVICE_ORDER = new LinkedList<>(List.of(
        BaseConstants.CR_MODULE_TREE, BaseConstants.CR_SERVICE_TREE, BaseConstants.CR_ROLE,
        BaseConstants.CR_SCHEMA, BaseConstants.CR_SCHEMA_VIEW, BaseConstants.CR_ENTITY, BaseConstants.CR_HIERARCHY,
        BaseConstants.CR_API_DEFINITION, BaseConstants.CR_CROSS_SCHEMA_LINK, BaseConstants.PRINTER_PROFILE,
        BaseConstants.CR_ENDPOINT, BaseConstants.CR_BARCODE_TEMPLATE, BaseConstants.CR_RESTRICTION,
        BaseConstants.CR_FORM_CONFIG, BaseConstants.CR_SOAP_DEFINITION, BaseConstants.CR_EXTERNAL_SYSTEM,
        BaseConstants.CR_UPLOAD_FORM_BUILDER, BaseConstants.CR_DYNAMIC_QUERY, BaseConstants.CR_COMPUTE,
        BaseConstants.CR_PRINTER_REPORT_GROUP, BaseConstants.CR_REPORT_PROFILE, BaseConstants.CR_MAPPING,
        BaseConstants.CR_EMAIL_TEMPLATE, BaseConstants.CR_EVALUATE_AND_FILTER, BaseConstants.CR_EVALUATE_AND_UPDATE,
        BaseConstants.CR_WIDGETS, BaseConstants.CR_USER_GROUP, BaseConstants.CR_SMART_ANALYTICS,
        BaseConstants.CR_DATA_SERVICE_FILTER, BaseConstants.CR_USER, BaseConstants.CR_PRINT_PROFILE,
        BaseConstants.CR_WORKFLOW, BaseConstants.CR_MASTER_PLANNER_SERVICE, BaseConstants.CR_RULE,
        BaseConstants.CR_RULE_SET, BaseConstants.CR_TRANSFORM_AND_TRANSLATE, BaseConstants.CR_TRANSLATOR,
        BaseConstants.CR_PARAM_SET_CONFIG, BaseConstants.CR_AUDIT_FILTER));

    public static final List<String> CR_UCBOS_MODULES = List.of("baseconfig", INTEGRATION_COLLECTION, "privileges",
        RULES_AND_WORKFLOWS, "enterpriseorg");

    public static final List<String> SPECIFIC_COMPOSITIONS = List.of(CR_SCHEMA_CONFIG, CR_FORM_CONFIG,
        CR_CROSS_SCHEMA_LINK, "Master Planner Config", "Workflows", CR_ENTITY, CR_USER_GROUP, "End Point", "Users");

    public static final List<String> CR_EXPORT_STATUSES =
        List.of(CR_STATUS_COMPLETED, CR_STATUS_IN_PROGRESS, CR_STATUS_EXPIRED, CR_STATUS_FAILED, CR_STATUS_DRAFT);

    public static final List<String> CR_IMPORT_STATUSES =
        List.of(CR_STATUS_COMPLETED, CR_STATUS_IN_PROGRESS, CR_STATUS_EXPIRED, CR_STATUS_FAILED, CR_STATUS_DRAFT,
            CR_INITIATED);
    public static final String CR_ROLLBACK_FAILED_TO_COMPLETE = "Rollback failed to complete for file - ";
    public static final String CR_ROLLBACK_COMPLETED = "Rollback completed successfully for file - ";
    public static final String BUILD_VERSION_SNAPSHOT = "-SNAPSHOT";
    public static final String COMPOSITION_RECASTER_IMPORT = "Composition Recaster Import";
    public static final String CR_BASE_FUNCTION = "basefunction";
    public static final String CR_SUB_FORM = "subform";
    public static final String CR_NOT_APPLICABLE = "NA";

    /**
     * Form Constants
     */

    public static final String FORM_CONFIG_FIELD_TYPE = "field";

    public static final String TRANSFORM_AND_TRANSLATE = "transformandtranslate";
    public static final String FORM_CONFIG = "formconfig";
    public static final String FORM_CONFIG_BASE_PATH = "/formConfig/";
    public static final String UPLOAD_FORM_BUILDER = "uploadformbuilder";
    public static final String RULE_SET = "ruleset";
    public static final String COMPUTE = "compute";
    public static final String BARCODE_TEMPLATE_CONFIG = "barcodetemplateconfig";
    public static final String EXTERNAL_SYSTEM = "externalsystem";
    public static final String RESTRICTION = "restriction";
    public static final String PRINTER_REPORT_GROUP = "printerreportgroup";
    public static final String SMART_ANALYTICS_CONFIG = "smartanalytics";
    public static final String REPORT_PROFILE = "reportprofile";
    public static final String ROLE = "role";
    public static final String USER_GROUP_CONFIG = "usergroup";
    public static final String ACCESSIBLE_TO = "accessibleTo";
    public static final String CHECK_ACCESSIBLE_TO = "checkAccessibleTo";

    public static final String SQUARE_ROOT = "sqrt";
    public static final String POWER = "pow";
    public static final String STANDARD_DEVIATION = "stddev";
    public static final String MODULUS = "mod";
    public static final String FLOOR = "floor";
    public static final String CEILING = "ceiling";
    public static final String SUBSTRING = "substring";
    public static final String SUBSTRING_AFTER = "substring_after";
    public static final String SUBSTRING_BEFORE = "substring_before";
    public static final String UPPERCASE = "uppercase";
    public static final String LOWERCASE = "lowercase";
    public static final String STARTS_WITH = "starts_with";
    public static final String ENDS_WITH = "ends_with";
    public static final String CONTAINS = "contains";
    public static final String CONCAT = "concat";
    public static final String TRIM = "trim";
    public static final String REPLACE = "replace";
    public static final String CAPITALIZE = "capitalize";
    public static final String FORM_SCHEMA_ELEMENT_NAME = "formElementSchemaName";

    /**
     * Azure Constants
     */
    public static final String TENANT_ID = "tenantId";
    public static final String PUBLIC_CLIENT_ID = "publicClientId";
    public static final String CONFIDENTIAL_CLIENT_ID = "confidentialClientId";
    public static final String AZURE_CLIENT_SECRET = "clientSecret";

    /**
     * XML Features
     */
    public static final String FEATURE_DISALLOW_DOCTYPE_DECLARATION =
        "http://apache.org/xml/features/disallow-doctype-decl";
    public static final String FEATURE_EXTERNAL_GENERAL_ENTITIES =
        "http://xml.org/sax/features/external-general-entities";
    public static final String FEATURE_EXTERNAL_PARAMETER_ENTITIES =
        "http://xml.org/sax/features/external-parameter-entities";
    public static final String FEATURE_NON_VALIDATING_LOAD_EXTERNAL_DTD
        = "http://apache.org/xml/features/nonvalidating/load-external-dtd";

    /**
     * ServiceDefinition Constants
     */
    public static final String SCRIPT_DEFINITION = "scriptdefinition";
    public static final String SCRIPT_DEFINITION_PREFIX = "/ucbos/scriptdefinition/";
    public static final String[] SCRIPT_DEFINITION_COLLECTIONS = {DASHBOARD_TYPE_SERVICE, SCRIPT_DEFINITION};
    public static final String SCRIPT_DEFINITION_NAME_ELEMENT = "scriptDefinitionName";
    public static final String SCRIPT_ORCHESTRATION_QUEUE_SUFFIX = "_Script_Orchestration_Processing_Queue";
    public static final String SCRIPT_ORCHESTRATION_ACK_QUEUE_SUFFIX = "_Script_Orchestration_ACK_Queue";
    public static final String SCRIPT_ORCHESTRATION_FLOWABLE_QUEUE_SUFFIX
        = "_Script_Orchestration_Processing_Flowable_Queue";
    public static final String SCRIPT_ORCHESTRATION_ACK_FLOWABLE_QUEUE_SUFFIX
        = "_Script_Orchestration_ACK_Flowable_Queue";



    /**
     * Facial recognition constants
     */
    public static final String ENROLLMENT_ID = "enrollmentId";
    public static final String NEW_ENROLLMENT_ID = "newEnrollmentId";
    public static final String ENROLL_FACE_DATA_PARTIAL_URI = "/aiml-services/face-identity/v1/enroll";
    public static final String UPDATE_ENROLLMENT_ID_PARTIAL_URI = "/aiml-services/face-identity/v1/update";
    public static final String DELETE_FACE_DATA_PARTIAL_URI = "/aiml-services/face-identity/v1/delete";
    public static final String RECOGNIZE_FACE_DATA_PARTIAL_URI = "/aiml-services/face-identity/v1/recognize";
    public static final String FACIAL_DATA = "facialData";
    public static final String FACIAL_IMAGE = "facialImage";
    public static final String FACIAL_IMAGE_PARTIAL_URI = "/ucbos/facialImage/";
    
    /**
     * Proxy service constants
     */
    public static final String AIML_SERVICE_PARTIAL_URL = "/aiml-services/ucbos/aiml/";
    public static final String LOG_SEND_POST_REQUEST = "Sending POST request to {}";
    public static final String LOG_REQUEST_FAILED = "Request failed for URL: ";
    public static final String LOG_RETRY_REQUEST = "Retrying request to {} (attempt {}), reason: {}";
    public static final String LOG_RECEIVED_RESPONSE = "Successfully received response from {}";

    public static final String INBOUND_API_DYNAMIC_QUERY = "DYNAMIC QUERY";
    public static final String INBOUND_API_WORKFLOW = "WORKFLOW";
    public static final String INBOUND_API_BUSINESS_SERVICE = "BUSINESS SERVICE";

    public static final String RABBITMQ_HOST = "rabbitmq.host";
    public static final String RABBITMQ_PORT = "rabbitmq.port";
    public static final String RABBITMQ_USERNAME = "rabbitmq.username";
    public static final String RABBITMQ_PASSWORD = "rabbitmq.password";
    public static final String RABBITMQ_VHOST = "rabbitmq.vhost";
    public static final String POSTGRES_DRIVER = "postgres.driver";
    public static final String POSTGRES_URI = "postgres.db.uri";
    public static final String POSTGRES_HOST = "postgres.host";
    public static final String POSTGRES_PORT = "postgres.port";
    public static final String POSTGRES_USERNAME = "postgres.dml.username";
    public static final String POSTGRES_PASSWORD = "postgres.dml.password";
    public static final String POSTGRES_MAXSIZEPOOL = "postgres.maxpoolsize";
    public static final String POSTGRES_DBSCHEMA = "postgres.db.schema";
    public static final String POSTGRES_DBNAME = "postgres.db.name";
    public static final String POSTGRES_SSLENABLED = "postgres.cluster.enabled";
    public static final String REDIS_HOST = "redis.host";
    public static final String REDIS_PORT = "redis.port";
    /**
     * Constructor for BaseConstants
     */
    private BaseConstants() {

    }

    /**
     * Redis Cache
     */
    public static final String MAX_MEMORY_POLICY = "maxmemory-policy";

}

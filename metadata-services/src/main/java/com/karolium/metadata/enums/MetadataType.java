package com.karolium.metadata.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum MetadataType {

    DYNAMIC_QUERY("Dynamic Query"),
    OUTBOUND_API("Outbound API"),
    INBOUND_API("Inbound API"),
    SCHEMA_CONFIG("Schema Config"),
    EVALUATE_AND_UPDATE("Evaluate and Update"),
    EVALUATE_AND_FILTER("Evaluate and Filter"),
    SCHEMA_VIEW("Schema View"),
    MAPPING("Mapping"),
    RULE_SET("Rule Set"),
    WORKFLOW("Workflow"),
    LOOKUPS("LookUps"),
    SSL_CERTIFICATE("SSL Certificate"),
    TRANSFORMATIONS("transformations"),
    COMPANIES("Companies"),
    CERTIFICATE("Certificate"),
    TRANSFORM_AND_TRANSLATE("Transform and Translate"),
    COMPANY("Company"),
    OPERATING_USER("Operating User"),
    BUSINESS_SERVICE("Business Service"),
    COMPUTE("Compute"),
    CROSS_SCHEMA_LINKAGE("Cross Schema Linkage"),
    EMAIL_TEMPLATE("Email Template"),
    APPDATA("App Data"),
    APPROVAL("Approval"),
    ARCHIVE_PURGE_CONFIG("Archive Purge Config"),
    EXTERNAL_SYSTEM("External System"),
    BARCODE_TEMPLATES("Barcode Templates"),
    PARAM_SET_CONFIG("Param Set Config"),
    ENTITY("Entity"),
    FORM_PAGES("form pages"),
    MASTER_PLANNER_CONFIG("master planner config"),
    TRANSLATOR("TRANSLATOR"),
    UPLOAD_FORM_BUILDER("Upload Form Builder"),
    SOAP_DEFINITION("Soap Definition"),
    DATA_LOADER("Data Loader"),
    PRINTER_REPORT_GROUP("Printer Report Group"),
    PRINTER("Printer"),
    COMPUTE_CONFIG("Compute Config"),
    MENUS("Menus"),
    CREDENTIALS("Credentials"),
    USER("User"),
    REPORTS("Reports"),
    //AIML Service
    DATA_PREPARATION("Data Preparation"),
    DATA_TREATMENT("Data Treatment"),
    MODEL("Model"),
    PRINTER_REPORT("printer_report"),
    ROLE("roles"),
    INTEGRATION("integration"),
    USER_GROUP("User Group"),
    MAPPINGS("Mappings"),
    DASHBOARD("Dashboard");
    //TODO Add all Metadata Types

    private final String displayName;

    MetadataType(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }

    @JsonCreator
    public static MetadataType fromValue(String value) {
        for (MetadataType type : MetadataType.values()) {
            if (type.name().equalsIgnoreCase(value) || type.displayName.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown MetadataType: " + value);
    }
}
package com.karolium.metadata.constants;

/**
 * Class for Util Constants
 *
 * @author Srinivas
 */
public final class UtilConstants {

    /**
     * Constructor for UtilConstants
     */
    private UtilConstants() {

    }

    /**
     * Attachments Mime Type Constants
     */
    public static final String MIME_TYPE_XLSX = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    public static final String MIME_TYPE_PPTX =
        "application/vnd.openxmlformats-officedocument.presentationml.presentation";
    public static final String MIME_TYPE_DOCX =
        "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
    public static final String MIME_TYPE_DOC = "application/msword";
    public static final String MIME_TYPE_PPT = "application/vnd.ms-powerpoint";
    public static final String MIME_TYPE_TXT = "text/plain";
    public static final String MIME_TYPE_XML = "application/xml";
    public static final String MIME_TYPE_JSON = "application/json";
    public static final String MIME_TYPE_JPEG = "image/jpeg";
    public static final String MIME_TYPE_PNG = "image/png";
    public static final String MIME_TYPE_PDF = "application/pdf";
    public static final String MIME_TYPE_AVIF = "image/avif";
    public static final String MIME_TYPE_MP4 = "video/mp4";
    public static final String MIME_TYPE_MPEG = "video/mpeg";
    public static final String MIME_TYPE_3GP = "video/3gpp";
    public static final String MIME_TYPE_AVI = "video/x-msvideo";
    public static final String MIME_TYPE_WEBM = "video/webm";
    public static final String MIME_TYPE_MP3 = "audio/mpeg";
    public static final String MIME_TYPE_CDA = "application/x-cdf";
    public static final String MIME_TYPE_MID = "audio/midi";
    public static final String MIME_TYPE_MIDI = "audio/x-midi";

    /**
     * File Extension Constants
     */
    public static final String FILE_EXTENSION_EXCEL = ".xlsx";
    public static final String FILE_EXTENSION_TEXT = ".txt";
    public static final String FILE_EXTENSION_XML = ".xml";
    public static final String FILE_EXTENSION_JSON = ".json";
    public static final String FILE_EXTENSION_PARQUET = ".parquet";
    public static final String FILE_EXTENSION_DOC = ".doc";
    public static final String FILE_EXTENSION_DOCX = ".docx";
    public static final String FILE_EXTENSION_PDF = ".pdf";
    public static final String FILE_EXTENSION_PPT = ".ppt";
    public static final String FILE_EXTENSION_PPTX = ".pptx";
    public static final String FILE_EXTENSION_CSV = ".csv";
    public static final String FILE_EXTENSION_PSV = ".psv";
    public static final String FILE_EXTENSION_TSV = ".tsv";
    public static final String IMAGE_FILE_EXTENSION_JPEG = ".jpeg";
    public static final String IMAGE_FILE_EXTENSION_JPG = ".jpg";
    public static final String IMAGE_FILE_EXTENSION_PNG = ".png";
    public static final String IMAGE_FILE_EXTENSION_AVIF = ".avif";
    public static final String VIDEO_FILE_EXTENSION_MP4 = ".mp4";
    public static final String VIDEO_FILE_EXTENSION_MPEG = ".mpeg";
    public static final String VIDEO_FILE_EXTENSION_3GP = ".3gp";
    public static final String VIDEO_FILE_EXTENSION_AVI = ".avi";
    public static final String AUDIO_FILE_EXTENSION_WEBM = ".webm";
    public static final String AUDIO_FILE_EXTENSION_MP3 = ".mp3";
    public static final String AUDIO_FILE_EXTENSION_CDA = ".cda";
    public static final String AUDIO_FILE_EXTENSION_MID = ".mid";
    public static final String AUDIO_FILE_EXTENSION_MIDI = ".midi";
    public static final String AUDIO_FILE_EXTENSION_WEBA = ".weba";

    /**
     * Datatype Constants
     */
    public static final String JSON_DATATYPE = "json";
    public static final String XML_DATATYPE = "xml";
    public static final String DELIMITED_DATATYPE = "delimitedfile";
    public static final String XLS_DATATYPE = "xls";

    /**
     * Delimiter Constants
     */
    public static final String DELIMITER_COMMA = ",";
    public static final String DELIMITER_PIPE = "|";
    public static final String DELIMITER_TAB = "\\t";

    /**
     * Misc Constants
     */
    public static final char DOT_CHARACTER = '.';
    public static final String REQUEST_HEADER_ORIGIN = "origin";
    public static final String REQUEST_HEADER_REFERER = "referer";
    public static final String REQUEST_HEADER_AUTHORIZATION = "Authorization";


    /**
     * Active MQ Constant
     */
    public static final String ACTION_QUEUE_SUFFIX = "_Action_Queue";
    public static final String WORKFLOW_REPROCESS_QUEUE_SUFFIX = "_Workflow_Reprocess_Queue";

    /**
     * Proxy Constants
     */
    public static final String HTTP_PROXY_HOST_CUSTOM = "54.205.235.89";
  
     /**
     * ML Constants
     */
    public static final String ML_TRAINING_QUEUE_SUFFIX = "_ML_Training_Queue";
    public static final String ML_EXECUTION_QUEUE_SUFFIX = "_ML_Execution_Queue";
    public static final String ML_DATA_ANALYSIS_QUEUE_SUFFIX = "_ML_Data_Analysis_Queue";
    public static final String DATA_TREATMENT_ANALYSIS_QUEUE_SUFFIX = "_Data_Treatment_And_Analysis_Queue";

    /**
     * URI Encode Constants
     */
    public static final String FORWARD_SLASH = "/";
    public static final String ASTERISK = "*";
    public static final String ENCODED_VALUE_FOR_ASTERISK = "%2A";
    public static final String ENCODED_URI = "Encoded URI {}";

    /**
     * Numerics constants
     */
    public static final int CAMEL_CONTEXT_THREAD_POOL_MAX_SIZE = 100;

    /**
     * Composition Recaster constants
     */
    public static final String CR_AWS_S3_COMMON_BASE_PREFIX = "ucbos.aws.s3.common.baseprefix";
    public static final String CR_AWS_S3_COMMON_ACCESS_KEY = "ucbos.aws.s3.common.access-key";
    public static final String CR_AWS_S3_COMMON_SECRET_KEY = "ucbos.aws.s3.common.secret-key";
    public static final String CR_AWS_S3_COMMON_REGION = "ucbos.aws.s3.common.region";

    /**
     * Content type constants
     */
    public static final String CONTENT_TYPE_TEXT_HTML = "text/html";

    /**
     * File extension type constants
     */
    public static final String FILE_EXTENSION_TYPE_HTML = "html";

    /**
     * Base prefix constants
     */
    public static final String BASE_PREFIX = "internal";
    public static final String ENVIRONMENT = "Development";
    public static final String TENANT_ID = "tenantId";
    public static final String MICROSOFT_LOGIN_URL = "https://login.microsoftonline.com/";

    /**
     * UCBOS Database constants
     */
    public static final String  UCBOS_CONTENT_DATABASE_NAME = "ucbos";
    public static final String  UCBOS_EXTENSION_DATABASE_VERSION = "ucbos-extension";

}

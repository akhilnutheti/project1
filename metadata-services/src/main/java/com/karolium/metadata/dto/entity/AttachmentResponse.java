package com.karolium.metadata.dto.entity;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AttachmentResponse {

    private Long   id;
    private Long   recordId;
    private String uuid;
    private String s3Path;
    private String fileName;
    private Long   fileSize;
    private String contentType;
    private String createdByUserName;
    private String createdDateTime;
    private String downloadUrl;
}
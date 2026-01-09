package com.example.ticketing.dto;

import java.time.Instant;

public class AttachmentView {
    private Long id;
    private String filename;
    private String contentType;
    private Long uploaderId;
    private String uploaderName;
    private Instant createdAt;

    public AttachmentView(Long id, String filename, String contentType, Long uploaderId, String uploaderName, Instant createdAt) {
        this.id = id;
        this.filename = filename;
        this.contentType = contentType;
        this.uploaderId = uploaderId;
        this.uploaderName = uploaderName;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getFilename() {
        return filename;
    }

    public String getContentType() {
        return contentType;
    }

    public Long getUploaderId() {
        return uploaderId;
    }

    public String getUploaderName() {
        return uploaderName;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

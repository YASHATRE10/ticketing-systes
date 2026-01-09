package com.example.ticketing.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "attachments")
public class Attachment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Ticket ticket;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private User uploader;

    @Column(nullable = false)
    private String filename;

    @Column(nullable = false)
    private String contentType;

    @Column(nullable = false)
    private String storagePath;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public Attachment() {
    }

    public Attachment(Ticket ticket, User uploader, String filename, String contentType, String storagePath) {
        this.ticket = ticket;
        this.uploader = uploader;
        this.filename = filename;
        this.contentType = contentType;
        this.storagePath = storagePath;
    }

    public Long getId() {
        return id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public User getUploader() {
        return uploader;
    }

    public String getFilename() {
        return filename;
    }

    public String getContentType() {
        return contentType;
    }

    public String getStoragePath() {
        return storagePath;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

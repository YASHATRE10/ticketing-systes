package com.example.ticketing.dto;

import java.time.Instant;

public class CommentView {
    private Long id;
    private Long authorId;
    private String authorName;
    private String body;
    private Instant createdAt;

    public CommentView(Long id, Long authorId, String authorName, String body, Instant createdAt) {
        this.id = id;
        this.authorId = authorId;
        this.authorName = authorName;
        this.body = body;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getBody() {
        return body;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

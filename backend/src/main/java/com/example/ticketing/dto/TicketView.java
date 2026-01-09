package com.example.ticketing.dto;

import com.example.ticketing.model.TicketPriority;
import com.example.ticketing.model.TicketStatus;
import java.time.Instant;

public class TicketView {
    private Long id;
    private String subject;
    private String description;
    private TicketPriority priority;
    private TicketStatus status;
    private Long ownerId;
    private String ownerName;
    private Long assigneeId;
    private String assigneeName;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Integer rating;
    private String resolutionFeedback;

    public TicketView(Long id, String subject, String description, TicketPriority priority, TicketStatus status,
                      Long ownerId, String ownerName, Long assigneeId, String assigneeName,
                      Instant createdAt, Instant updatedAt, Instant closedAt, Integer rating, String resolutionFeedback) {
        this.id = id;
        this.subject = subject;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.assigneeId = assigneeId;
        this.assigneeName = assigneeName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.closedAt = closedAt;
        this.rating = rating;
        this.resolutionFeedback = resolutionFeedback;
    }

    public Long getId() {
        return id;
    }

    public String getSubject() {
        return subject;
    }

    public String getDescription() {
        return description;
    }

    public TicketPriority getPriority() {
        return priority;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public String getAssigneeName() {
        return assigneeName;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Instant getClosedAt() {
        return closedAt;
    }

    public Integer getRating() {
        return rating;
    }

    public String getResolutionFeedback() {
        return resolutionFeedback;
    }
}

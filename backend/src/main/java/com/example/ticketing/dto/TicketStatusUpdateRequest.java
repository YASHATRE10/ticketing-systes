package com.example.ticketing.dto;

import com.example.ticketing.model.TicketStatus;
import jakarta.validation.constraints.NotNull;

public class TicketStatusUpdateRequest {
    @NotNull
    private TicketStatus status;

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }
}

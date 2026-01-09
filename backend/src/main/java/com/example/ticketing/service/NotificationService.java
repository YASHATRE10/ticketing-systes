package com.example.ticketing.service;

import com.example.ticketing.model.Ticket;
import com.example.ticketing.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public void ticketCreated(Ticket ticket) {
        log.info("Notify: ticket {} created for {}", ticket.getId(), ticket.getOwner().getEmail());
    }

    public void ticketStatusChanged(Ticket ticket) {
        log.info("Notify: ticket {} status changed to {}", ticket.getId(), ticket.getStatus());
    }

    public void ticketAssigned(Ticket ticket, User assignee) {
        log.info("Notify: ticket {} assigned to {}", ticket.getId(), assignee.getEmail());
    }

    public void ticketCommented(Ticket ticket, User author, String body) {
        log.info("Notify: ticket {} new comment by {}: {}", ticket.getId(), author.getEmail(), body);
    }

    public void ticketAttachmentAdded(Ticket ticket, User author, String filename) {
        log.info("Notify: ticket {} new attachment by {}: {}", ticket.getId(), author.getEmail(), filename);
    }
}

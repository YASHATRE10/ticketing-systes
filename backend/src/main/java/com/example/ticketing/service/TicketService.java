package com.example.ticketing.service;

import com.example.ticketing.dto.*;
import com.example.ticketing.model.*;
import com.example.ticketing.repository.AttachmentRepository;
import com.example.ticketing.repository.CommentRepository;
import com.example.ticketing.repository.TicketRepository;
import com.example.ticketing.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final AttachmentRepository attachmentRepository;
    private final NotificationService notificationService;

    private final Path uploadDir;

    public TicketService(TicketRepository ticketRepository,
                         UserRepository userRepository,
                         CommentRepository commentRepository,
                         AttachmentRepository attachmentRepository,
                         NotificationService notificationService) throws IOException {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
        this.attachmentRepository = attachmentRepository;
        this.notificationService = notificationService;
        this.uploadDir = Files.createDirectories(Path.of("uploads"));
    }

    @Transactional
    public TicketView createTicket(User owner, TicketCreateRequest request) {
        Ticket ticket = new Ticket(request.getSubject(), request.getDescription(), request.getPriority(), owner);
        ticketRepository.save(ticket);
        notificationService.ticketCreated(ticket);
        return map(ticket);
    }

    public List<TicketView> listTickets(User requester, TicketStatus status, TicketPriority priority, Long assigneeId, String search) {
        Specification<Ticket> spec = Specification.where(null);

        if (status != null) {
            spec = spec.and((root, q, cb) -> cb.equal(root.get("status"), status));
        }
        if (priority != null) {
            spec = spec.and((root, q, cb) -> cb.equal(root.get("priority"), priority));
        }
        if (assigneeId != null) {
            spec = spec.and((root, q, cb) -> cb.equal(root.get("assignee").get("id"), assigneeId));
        }
        if (search != null && !search.isBlank()) {
            String like = "%" + search.toLowerCase() + "%";
            spec = spec.and((root, q, cb) -> cb.like(cb.lower(root.get("subject")), like));
        }
        if (requester.getRole() == Role.USER) {
            spec = spec.and((root, q, cb) -> cb.equal(root.get("owner"), requester));
        }
        List<Ticket> tickets = ticketRepository.findAll(spec);
        return tickets.stream().map(this::map).collect(Collectors.toList());
    }

    public TicketView getTicketView(User requester, Long id) {
        Ticket ticket = getAccessibleTicket(requester, id);
        return map(ticket);
    }

    @Transactional
    public TicketView updateStatus(User requester, Long ticketId, TicketStatus newStatus) {
        Ticket ticket = getAccessibleTicket(requester, ticketId);
        if (requester.getRole() == Role.USER && !ticket.getOwner().getId().equals(requester.getId())) {
            throw new IllegalStateException("Users may only update their own tickets");
        }
        ticket.setStatus(newStatus);
        ticket.setUpdatedAt(Instant.now());
        if (newStatus == TicketStatus.RESOLVED || newStatus == TicketStatus.CLOSED) {
            ticket.setClosedAt(Instant.now());
        }
        notificationService.ticketStatusChanged(ticket);
        return map(ticketRepository.save(ticket));
    }

    @Transactional
    public TicketView assignTicket(User requester, Long ticketId, Long assigneeId) {
        if (requester.getRole() == Role.USER) {
            throw new IllegalStateException("Users cannot reassign tickets");
        }
        Ticket ticket = getAccessibleTicket(requester, ticketId);
        User assignee = userRepository.findById(assigneeId).orElseThrow();
        if (assignee.getRole() == Role.USER) {
            throw new IllegalArgumentException("Assignee must be an agent or admin");
        }
        ticket.setAssignee(assignee);
        ticket.setUpdatedAt(Instant.now());
        notificationService.ticketAssigned(ticket, assignee);
        return map(ticketRepository.save(ticket));
    }

    @Transactional
    public CommentView addComment(User requester, Long ticketId, String body) {
        Ticket ticket = getAccessibleTicket(requester, ticketId);
        Comment comment = new Comment(ticket, requester, body);
        commentRepository.save(comment);
        notificationService.ticketCommented(ticket, requester, body);
        return new CommentView(comment.getId(), requester.getId(), requester.getFullName(), comment.getBody(), comment.getCreatedAt());
    }

    public List<CommentView> listComments(User requester, Long ticketId) {
        Ticket ticket = getAccessibleTicket(requester, ticketId);
        return commentRepository.findByTicketOrderByCreatedAtAsc(ticket).stream()
                .map(c -> new CommentView(c.getId(), c.getAuthor().getId(), c.getAuthor().getFullName(), c.getBody(), c.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Transactional
    public AttachmentView addAttachment(User requester, Long ticketId, MultipartFile file) throws IOException {
        Ticket ticket = getAccessibleTicket(requester, ticketId);
        String storedName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path target = uploadDir.resolve(storedName);
        Files.copy(file.getInputStream(), target);
        Attachment attachment = new Attachment(ticket, requester, file.getOriginalFilename(), file.getContentType(), target.toString());
        attachmentRepository.save(attachment);
        notificationService.ticketAttachmentAdded(ticket, requester, file.getOriginalFilename());
        return new AttachmentView(attachment.getId(), attachment.getFilename(), attachment.getContentType(), requester.getId(), requester.getFullName(), attachment.getCreatedAt());
    }

    public List<AttachmentView> listAttachments(User requester, Long ticketId) {
        Ticket ticket = getAccessibleTicket(requester, ticketId);
        return attachmentRepository.findByTicket(ticket).stream()
                .map(a -> new AttachmentView(a.getId(), a.getFilename(), a.getContentType(), a.getUploader().getId(), a.getUploader().getFullName(), a.getCreatedAt()))
                .collect(Collectors.toList());
    }

    @Transactional
    public TicketView rateTicket(User requester, Long ticketId, int rating, String feedback) {
        Ticket ticket = getAccessibleTicket(requester, ticketId);
        if (!ticket.getOwner().getId().equals(requester.getId())) {
            throw new IllegalStateException("Only the ticket owner can rate resolution");
        }
        ticket.setRating(rating);
        ticket.setResolutionFeedback(feedback);
        ticket.setUpdatedAt(Instant.now());
        return map(ticketRepository.save(ticket));
    }

    public Attachment getAttachment(User requester, Long attachmentId) {
        Attachment attachment = attachmentRepository.findById(attachmentId).orElseThrow();
        getAccessibleTicket(requester, attachment.getTicket().getId());
        return attachment;
    }

    private Ticket getAccessibleTicket(User requester, Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow();
        if (requester.getRole() == Role.USER && !ticket.getOwner().getId().equals(requester.getId())) {
            throw new IllegalStateException("Access denied to ticket");
        }
        return ticket;
    }

    private TicketView map(Ticket ticket) {
        return new TicketView(
                ticket.getId(),
                ticket.getSubject(),
                ticket.getDescription(),
                ticket.getPriority(),
                ticket.getStatus(),
                ticket.getOwner() != null ? ticket.getOwner().getId() : null,
                ticket.getOwner() != null ? ticket.getOwner().getFullName() : null,
                ticket.getAssignee() != null ? ticket.getAssignee().getId() : null,
                ticket.getAssignee() != null ? ticket.getAssignee().getFullName() : null,
                ticket.getCreatedAt(),
                ticket.getUpdatedAt(),
                ticket.getClosedAt(),
                ticket.getRating(),
                ticket.getResolutionFeedback());
    }
}

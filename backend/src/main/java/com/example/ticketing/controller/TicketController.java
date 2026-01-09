package com.example.ticketing.controller;

import com.example.ticketing.dto.*;
import com.example.ticketing.model.TicketPriority;
import com.example.ticketing.model.TicketStatus;
import com.example.ticketing.model.User;
import com.example.ticketing.repository.UserRepository;
import com.example.ticketing.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*")
public class TicketController {
    private final TicketService ticketService;
    private final UserRepository userRepository;

    public TicketController(TicketService ticketService, UserRepository userRepository) {
        this.ticketService = ticketService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<TicketView> create(@Valid @RequestBody TicketCreateRequest request, Principal principal) {
        User user = currentUser(principal);
        return ResponseEntity.ok(ticketService.createTicket(user, request));
    }

    @GetMapping
    public ResponseEntity<List<TicketView>> list(@RequestParam(required = false) TicketStatus status,
                                                 @RequestParam(required = false) TicketPriority priority,
                                                 @RequestParam(required = false) Long assigneeId,
                                                 @RequestParam(required = false) String search,
                                                 Principal principal) {
        User user = currentUser(principal);
        return ResponseEntity.ok(ticketService.listTickets(user, status, priority, assigneeId, search));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketView> detail(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(ticketService.getTicketView(currentUser(principal), id));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TicketView> updateStatus(@PathVariable Long id,
                                                   @Valid @RequestBody TicketStatusUpdateRequest req,
                                                   Principal principal) {
        return ResponseEntity.ok(ticketService.updateStatus(currentUser(principal), id, req.getStatus()));
    }

    @PutMapping("/{id}/assign")
    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    public ResponseEntity<TicketView> assign(@PathVariable Long id,
                                             @Valid @RequestBody AssignRequest req,
                                             Principal principal) {
        return ResponseEntity.ok(ticketService.assignTicket(currentUser(principal), id, req.getAssigneeId()));
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<CommentView> addComment(@PathVariable Long id,
                                                  @Valid @RequestBody CommentRequest req,
                                                  Principal principal) {
        return ResponseEntity.ok(ticketService.addComment(currentUser(principal), id, req.getBody()));
    }

    @GetMapping("/{id}/comments")
    public ResponseEntity<List<CommentView>> comments(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(ticketService.listComments(currentUser(principal), id));
    }

    @PostMapping("/{id}/attachments")
    public ResponseEntity<AttachmentView> upload(@PathVariable Long id,
                                                 @RequestParam("file") MultipartFile file,
                                                 Principal principal) throws IOException {
        return ResponseEntity.ok(ticketService.addAttachment(currentUser(principal), id, file));
    }

    @GetMapping("/{id}/attachments")
    public ResponseEntity<List<AttachmentView>> attachments(@PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(ticketService.listAttachments(currentUser(principal), id));
    }

    @GetMapping("/attachments/{attachmentId}/download")
    public ResponseEntity<byte[]> download(@PathVariable Long attachmentId, Principal principal) throws IOException {
        var attachment = ticketService.getAttachment(currentUser(principal), attachmentId);
        byte[] content = Files.readAllBytes(Path.of(attachment.getStoragePath()));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + attachment.getFilename())
                .contentType(MediaType.parseMediaType(attachment.getContentType()))
                .body(content);
    }

    @PostMapping("/{id}/rating")
    public ResponseEntity<TicketView> rate(@PathVariable Long id,
                                           @Valid @RequestBody RatingRequest req,
                                           Principal principal) {
        return ResponseEntity.ok(ticketService.rateTicket(currentUser(principal), id, req.getRating(), req.getFeedback()));
    }

    private User currentUser(Principal principal) {
        return userRepository.findByEmail(principal.getName()).orElseThrow();
    }
}

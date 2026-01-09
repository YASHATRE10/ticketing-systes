package com.example.ticketing.repository;

import com.example.ticketing.model.Ticket;
import com.example.ticketing.model.TicketPriority;
import com.example.ticketing.model.TicketStatus;
import com.example.ticketing.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long>, JpaSpecificationExecutor<Ticket> {
    List<Ticket> findByOwner(User owner);
}

package com.example.tickets.repository;

import com.example.tickets.domain.Ticket;
import com.example.tickets.domain.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
  Page<Ticket> findByStatus(TicketStatus status, Pageable pageable);
  Page<Ticket> findByUsernameIgnoreCase(String username, Pageable pageable);
}

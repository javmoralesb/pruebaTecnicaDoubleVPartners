package com.example.tickets.service;

import com.example.tickets.domain.Ticket;
import com.example.tickets.domain.TicketStatus;
import com.example.tickets.repository.TicketRepository;
import com.example.tickets.web.dto.TicketCreateRequest;
import com.example.tickets.web.dto.TicketDTO;
import com.example.tickets.web.dto.TicketUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

  private final TicketRepository repo;

  public TicketService(TicketRepository repo) {
    this.repo = repo;
  }

  public TicketDTO create(TicketCreateRequest req) {
    Ticket t = new Ticket();
    t.setUsername(req.username());
    t.setStatus(req.status() == null ? TicketStatus.OPEN : req.status());
    Ticket saved = repo.save(t);
    return toDTO(saved);
  }

  public TicketDTO update(Long id, TicketUpdateRequest req) {
    Ticket t = repo.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Ticket not found: " + id));
    t.setUsername(req.username());
    if (req.status() != null) t.setStatus(req.status());
    return toDTO(repo.save(t));
  }

  public void delete(Long id) {
    if (!repo.existsById(id)) {
      throw new IllegalArgumentException("Ticket not found: " + id);
    }
    repo.deleteById(id);
  }

  public TicketDTO get(Long id) {
    return repo.findById(id).map(this::toDTO)
        .orElseThrow(() -> new IllegalArgumentException("Ticket not found: " + id));
  }

  public Page<TicketDTO> list(String username, TicketStatus status, Pageable pageable) {
    if (username != null && !username.isBlank()) {
      return repo.findByUsernameIgnoreCase(username, pageable).map(this::toDTO);
    } else if (status != null) {
      return repo.findByStatus(status, pageable).map(this::toDTO);
    } else {
      return repo.findAll(pageable).map(this::toDTO);
    }
  }

  private TicketDTO toDTO(Ticket t) {
    return new TicketDTO(t.getId(), t.getUsername(), t.getStatus(), t.getCreatedAt(), t.getUpdatedAt());
  }
}

package com.example.tickets.web;

import com.example.tickets.domain.TicketStatus;
import com.example.tickets.service.TicketService;
import com.example.tickets.web.dto.TicketCreateRequest;
import com.example.tickets.web.dto.TicketDTO;
import com.example.tickets.web.dto.TicketUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

  private final TicketService service;

  public TicketController(TicketService service) {
    this.service = service;
  }

  @PostMapping
  public TicketDTO create(@Valid @RequestBody TicketCreateRequest req) {
    return service.create(req);
  }

  @PutMapping("/{id}")
  public TicketDTO update(@PathVariable("id") Long id, @Valid @RequestBody TicketUpdateRequest req) {
    return service.update(id, req);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable("id") Long id) {
    service.delete(id);
  }

  @GetMapping("/{id}")
  public TicketDTO get(@PathVariable("id") Long id) {
    return service.get(id);
  }

  @GetMapping
  public Page<TicketDTO> list(
      @RequestParam(name = "username", required = false) String username,
      @RequestParam(name = "status", required = false) TicketStatus status,
      @RequestParam(name = "page", defaultValue = "0") int page,
      @RequestParam(name = "size", defaultValue = "10") int size
  ) {
    Pageable pageable = PageRequest.of(page, size);
    return service.list(username, status, pageable);
  }
}

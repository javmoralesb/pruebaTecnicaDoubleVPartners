package com.example.tickets.web;

import com.example.tickets.domain.TicketStatus;
import com.example.tickets.service.TicketService;
import com.example.tickets.web.dto.TicketCreateRequest;
import com.example.tickets.web.dto.TicketDTO;
import com.example.tickets.web.dto.TicketUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class TicketGraphQLController {

  private final TicketService service;

  public TicketGraphQLController(TicketService service) { this.service = service; }

  record TicketPageGql(java.util.List<TicketDTO> content, int totalElements, int totalPages, int number, int size) {}

  @QueryMapping
  public TicketPageGql tickets(@Argument String username, @Argument String status,
                               @Argument int page, @Argument int size) {
    var pageable = PageRequest.of(page, size);
    TicketStatus st = status != null ? TicketStatus.valueOf(status.toUpperCase()) : null;
    Page<TicketDTO> p = service.list(username, st, pageable);
    return new TicketPageGql(p.getContent(), (int) p.getTotalElements(), p.getTotalPages(), p.getNumber(), p.getSize());
  }

  @QueryMapping
  public TicketDTO ticket(@Argument Long id) {
    return service.get(id);
  }

  @MutationMapping
  public TicketDTO createTicket(@Argument String username, @Argument String status) {
    var st = status != null ? TicketStatus.valueOf(status.toUpperCase()) : null;
    return service.create(new TicketCreateRequest(username, st));
  }

  @MutationMapping
  public TicketDTO updateTicket(@Argument Long id, @Argument String username, @Argument String status) {
    var st = status != null ? TicketStatus.valueOf(status.toUpperCase()) : null;
    return service.update(id, new TicketUpdateRequest(username, st));
  }

  @MutationMapping
  public Boolean deleteTicket(@Argument Long id) {
    service.delete(id);
    return true;
  }
}

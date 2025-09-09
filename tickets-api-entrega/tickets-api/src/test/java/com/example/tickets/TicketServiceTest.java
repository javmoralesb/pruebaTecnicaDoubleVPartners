package com.example.tickets;

import com.example.tickets.domain.Ticket;
import com.example.tickets.domain.TicketStatus;
import com.example.tickets.repository.TicketRepository;
import com.example.tickets.service.TicketService;
import com.example.tickets.web.dto.TicketCreateRequest;
import com.example.tickets.web.dto.TicketDTO;
import com.example.tickets.web.dto.TicketUpdateRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

  @Mock
  TicketRepository repo;

  @InjectMocks
  TicketService service;

  Ticket sample;

  @BeforeEach
  void setup() {
    sample = new Ticket();
    sample.setId(1L);
    sample.setUsername("javier");
    sample.setStatus(TicketStatus.OPEN);
    sample.setCreatedAt(OffsetDateTime.now());
    sample.setUpdatedAt(OffsetDateTime.now());
  }

  @Test
  void create_shouldPersistWithDefaults() {
    when(repo.save(any(Ticket.class))).thenAnswer(inv -> {
      Ticket t = inv.getArgument(0);
      t.setId(10L);
      t.setCreatedAt(OffsetDateTime.now());
      t.setUpdatedAt(OffsetDateTime.now());
      return t;
    });

    TicketDTO dto = service.create(new TicketCreateRequest("javier", null));

    assertNotNull(dto.id());
    assertEquals("javier", dto.username());
    assertEquals(TicketStatus.OPEN, dto.status());

    ArgumentCaptor<Ticket> captor = ArgumentCaptor.forClass(Ticket.class);
    verify(repo).save(captor.capture());
    assertEquals("javier", captor.getValue().getUsername());
  }

  @Test
  void update_shouldModifyExisting() {
    when(repo.findById(1L)).thenReturn(Optional.of(sample));
    when(repo.save(any(Ticket.class))).thenAnswer(inv -> inv.getArgument(0));

    TicketDTO dto = service.update(1L, new TicketUpdateRequest("alex", TicketStatus.CLOSED));

    assertEquals(1L, dto.id());
    assertEquals("alex", dto.username());
    assertEquals(TicketStatus.CLOSED, dto.status());
  }

  @Test
  void get_shouldReturnIfExists() {
    when(repo.findById(1L)).thenReturn(Optional.of(sample));
    TicketDTO dto = service.get(1L);
    assertEquals("javier", dto.username());
  }

  @Test
  void delete_shouldDeleteIfExists() {
    when(repo.existsById(1L)).thenReturn(true);
    service.delete(1L);
    verify(repo).deleteById(1L);
  }

  @Test
  void list_shouldFilterByUsername() {
    when(repo.findByUsernameIgnoreCase(eq("javier"), any(PageRequest.class)))
        .thenReturn(new PageImpl<>(List.of(sample)));
    Page<TicketDTO> page = service.list("javier", null, PageRequest.of(0,5));
    assertEquals(1, page.getTotalElements());
  }
}

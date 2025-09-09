package com.example.tickets;

import com.example.tickets.domain.TicketStatus;
import com.example.tickets.service.TicketService;
import com.example.tickets.web.TicketController;
import com.example.tickets.web.dto.TicketDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TicketController.class)
class TicketControllerTest {

  @Autowired
  MockMvc mvc;

  @Autowired
  ObjectMapper mapper;

  @MockBean
  TicketService service;

  private TicketDTO dto(Long id, String username, TicketStatus status) {
    return new TicketDTO(id, username, status, OffsetDateTime.now(), OffsetDateTime.now());
  }

  @Test
  void POST_create_shouldReturnCreatedTicket() throws Exception {
    given(service.create(any())).willReturn(dto(1L, "javier", TicketStatus.OPEN));

    mvc.perform(post("/api/tickets")
        .contentType(MediaType.APPLICATION_JSON)
        .content("{"username":"javier","status":"OPEN"}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1L))
        .andExpect(jsonPath("$.username").value("javier"))
        .andExpect(jsonPath("$.status").value("OPEN"));
  }

  @Test
  void GET_list_shouldReturnPage() throws Exception {
    given(service.list(any(), any(), any(Pageable.class)))
        .willReturn(new PageImpl<>(List.of(dto(1L,"javier", TicketStatus.OPEN))));

    mvc.perform(get("/api/tickets?page=0&size=10"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content", hasSize(1)))
        .andExpect(jsonPath("$.content[0].username").value("javier"));
  }

  @Test
  void GET_get_shouldReturnOne() throws Exception {
    given(service.get(1L)).willReturn(dto(1L, "javier", TicketStatus.OPEN));

    mvc.perform(get("/api/tickets/1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1L))
        .andExpect(jsonPath("$.username").value("javier"));
  }
}

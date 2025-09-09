package com.example.tickets.web.dto;

import com.example.tickets.domain.TicketStatus;
import java.time.OffsetDateTime;

public record TicketDTO(
    Long id,
    String username,
    TicketStatus status,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}

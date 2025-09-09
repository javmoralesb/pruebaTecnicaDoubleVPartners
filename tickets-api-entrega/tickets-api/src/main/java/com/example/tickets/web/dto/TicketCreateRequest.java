package com.example.tickets.web.dto;

import com.example.tickets.domain.TicketStatus;
import jakarta.validation.constraints.NotBlank;

public record TicketCreateRequest(
    @NotBlank String username,
    TicketStatus status
) {}

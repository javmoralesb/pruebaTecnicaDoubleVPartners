package com.example.tickets.web.dto;

import com.example.tickets.domain.TicketStatus;
import jakarta.validation.constraints.NotBlank;

public record TicketUpdateRequest(
    @NotBlank String username,
    TicketStatus status
) {}

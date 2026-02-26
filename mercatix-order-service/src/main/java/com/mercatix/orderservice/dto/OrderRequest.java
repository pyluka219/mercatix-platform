package com.mercatix.orderservice.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record OrderRequest(
        @NotNull(message = "El userId es obligatorio")
        Long userId,
        @NotNull(message = "El importe es obligatorio")
        BigDecimal amount,
        String description
) {}
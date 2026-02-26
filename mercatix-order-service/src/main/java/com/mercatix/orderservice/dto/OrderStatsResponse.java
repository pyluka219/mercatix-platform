package com.mercatix.orderservice.dto;

public record OrderStatsResponse(
        Long userId,
        Double totalAmount,
        Long ordersCount,
        Long lastOrderId
) {}
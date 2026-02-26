package com.mercatix.orderservice.client;

public record UserResponse(
        Long id,
        String name,
        String email
) {}
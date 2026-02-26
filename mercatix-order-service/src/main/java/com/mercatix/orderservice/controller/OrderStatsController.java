package com.mercatix.orderservice.controller;

import com.mercatix.orderservice.dto.OrderStatsResponse;
import com.mercatix.orderservice.service.OrderStatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders/stats")
@RequiredArgsConstructor
public class OrderStatsController {

    private final OrderStatsService orderStatsService;

    @GetMapping("/user/{userId}")
    public OrderStatsResponse getStatsForUser(@PathVariable Long userId) {
        return orderStatsService.getStatsForUser(userId);
    }
}
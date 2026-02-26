package com.mercatix.orderservice.service;

import com.mercatix.orderservice.dto.OrderStatsResponse;
import com.mercatix.orderservice.model.Order;
import com.mercatix.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderStatsService {

    private final OrderRepository orderRepository;

    public OrderStatsResponse getStatsForUser(Long userId) {

        Double totalAmount = orderRepository.getTotalAmountByUser(userId);
        Long ordersCount = orderRepository.countOrdersByUser(userId);
        Order lastOrder = orderRepository.findLastOrderByUser(userId);

        return new OrderStatsResponse(
                userId,
                totalAmount,
                ordersCount,
                lastOrder != null ? lastOrder.getId() : null
        );
    }
}
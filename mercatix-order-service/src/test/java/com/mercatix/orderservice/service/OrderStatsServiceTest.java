package com.mercatix.orderservice.service;

import com.mercatix.orderservice.dto.OrderStatsResponse;
import com.mercatix.orderservice.model.Order; // o .entity.Order si lo tienes ahí
import com.mercatix.orderservice.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderStatsServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderStatsService orderStatsService;

    @Test
    void getStatsForUser_returnsStatsWithLastOrder() {
        Long userId = 1L;

        when(orderRepository.getTotalAmountByUser(userId)).thenReturn(150.50);
        when(orderRepository.countOrdersByUser(userId)).thenReturn(3L);

        Order lastOrder = Order.builder()
                .id(10L)
                .userId(userId)
                .amount(BigDecimal.valueOf(50.50))
                .description("Último pedido")
                .createdAt(LocalDateTime.now())
                .build();

        when(orderRepository.findLastOrderByUser(userId)).thenReturn(lastOrder);

        OrderStatsResponse stats = orderStatsService.getStatsForUser(userId);

        assertThat(stats.userId()).isEqualTo(userId);
        assertThat(stats.totalAmount()).isEqualTo(150.50);
        assertThat(stats.ordersCount()).isEqualTo(3L);
        assertThat(stats.lastOrderId()).isEqualTo(10L);
    }

    @Test
    void getStatsForUser_whenNoOrders_returnsZeroAndNullLastOrder() {
        Long userId = 2L;

        when(orderRepository.getTotalAmountByUser(userId)).thenReturn(0.0);
        when(orderRepository.countOrdersByUser(userId)).thenReturn(0L);
        when(orderRepository.findLastOrderByUser(userId)).thenReturn(null);

        OrderStatsResponse stats = orderStatsService.getStatsForUser(userId);

        assertThat(stats.userId()).isEqualTo(userId);
        assertThat(stats.totalAmount()).isEqualTo(0.0);
        assertThat(stats.ordersCount()).isEqualTo(0L);
        assertThat(stats.lastOrderId()).isNull();
    }
}
package com.mercatix.orderservice.service;

import com.mercatix.orderservice.client.UserClient;
import com.mercatix.orderservice.client.UserResponse;
import com.mercatix.orderservice.dto.OrderRequest;
import com.mercatix.orderservice.exception.ResourceNotFoundException;
import com.mercatix.orderservice.model.Order;
import com.mercatix.orderservice.model.Order.Status;
import com.mercatix.orderservice.repository.OrderRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrderRepository repo;
	private final UserClient userClient;
	private final OrderEventPublisher orderEventPublisher;

	public List<Order> findAll() {
		return repo.findAll();
	}

	public Order findById(Long id) {
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order with id " + id + " not found"));
	}

	public List<Order> findByUserId(Long userId) {
		return repo.findByUserId(userId);
	}

	public List<Order> findByStatus(Status status) {
		return repo.findByStatus(status);
	}

	private String generateOrderNumber() {
		return "ORD-" + System.currentTimeMillis();
	}

	public Order create(OrderRequest request) {
		UserResponse user;
		try {
			user = userClient.getUserById(request.userId());
		} catch (FeignException.NotFound ex) {
			// el user-service ha devuelto 404
			throw new ResourceNotFoundException("User with id " + request.userId() + " not found");
		} catch (FeignException ex) {
			// otros errores (500, timeouts, etc.)
			throw new RuntimeException("Error calling user-service: " + ex.getMessage(), ex);
		}

		if (user == null || user.id() == null) {
			throw new ResourceNotFoundException("User with id " + request.userId() + " not found");
		}

		Order order = Order.builder()
				.orderNumber(generateOrderNumber())
				.userId(user.id())
				.amount(request.amount())
				.description(request.description())
				.status(Status.CREATED)
				.build();

		Order saved = repo.save(order);
		// publicar evento en Kafka
		orderEventPublisher.publishOrderCreated(saved);

		return saved;
	}

	public void delete(Long id) {
		repo.delete(findById(id));
	}
}
package com.mercatix.orderservice.repository;

	import com.mercatix.orderservice.model.Order;
	import com.mercatix.orderservice.model.Order.Status;
	import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

	public interface OrderRepository extends JpaRepository<Order, Long> {

	    List<Order> findByUserId(Long userId);

	    List<Order> findByStatus(Status status);
	    
	    @Query("SELECT COALESCE(SUM(o.amount), 0) FROM Order o WHERE o.userId = :userId")
	    Double getTotalAmountByUser(@Param("userId") Long userId);

	    @Query("SELECT COUNT(o) FROM Order o WHERE o.userId = :userId")
	    Long countOrdersByUser(@Param("userId") Long userId);

	    @Query("SELECT o FROM Order o WHERE o.userId = :userId ORDER BY o.createdAt DESC")
	    Order findLastOrderByUser(@Param("userId") Long userId);
	}
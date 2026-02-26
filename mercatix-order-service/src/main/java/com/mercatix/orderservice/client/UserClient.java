package com.mercatix.orderservice.client;

import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "mercatix-user-service",
        url = "${mercatix.user-service.url:http://localhost:8081}"
)
public interface UserClient {

    @GetMapping("/users/{id}")
    @Retry(name = "userServiceRetry")
    @CircuitBreaker(name = "userServiceCB")
    UserResponse getUserById(@PathVariable("id") Long userId);
}
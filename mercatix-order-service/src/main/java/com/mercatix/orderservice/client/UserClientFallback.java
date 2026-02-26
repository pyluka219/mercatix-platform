package com.mercatix.orderservice.client;

import com.mercatix.orderservice.exception.RemoteServiceException;
import org.springframework.stereotype.Component;

@Component
public class UserClientFallback implements UserClient {

    @Override
    public UserResponse getUserById(Long userId) {
        throw new RemoteServiceException(
                "User service unavailable. Cannot fetch user with id " + userId
        );
    }
}
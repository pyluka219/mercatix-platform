package com.mercatix.authservice.service;

import com.mercatix.authservice.model.AuthUser;
import com.mercatix.authservice.repository.AuthUserRepository;
import com.mercatix.authservice.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthUserRepository repository;
    private final JwtService jwtService;

    public String register(String email, String password) {
        if (repository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        AuthUser user = AuthUser.builder()
                .email(email)
                .passwordHash(BCrypt.hashpw(password, BCrypt.gensalt()))
                .build();

        repository.save(user);
        return "User registered";
    }

    public String login(String email, String password) {
        AuthUser user = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!BCrypt.checkpw(password, user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(email);
    }
}
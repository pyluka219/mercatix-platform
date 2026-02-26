package com.mercatix.userservice.dto;

import com.mercatix.userservice.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name,

        @Email(message = "Email no válido")
        String email,

        User.Role role
) {}
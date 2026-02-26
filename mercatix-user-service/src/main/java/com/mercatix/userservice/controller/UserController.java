package com.mercatix.userservice.controller;

import com.mercatix.userservice.dto.UserRequest;
import com.mercatix.userservice.model.User;
import com.mercatix.userservice.model.User.Role;
import com.mercatix.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // Obtener todos los usuarios
    @GetMapping
    public List<User> getAll() {
        return service.findAll();
    }

    // Obtener solo usuarios activos
    @GetMapping("/active")
    public List<User> getActiveUsers() {
        return service.findActiveUsers();
    }

    // Obtener solo admins activos
    @GetMapping("/active/admins")
    public List<User> getActiveAdmins() {
        return service.findActiveByRole(Role.ADMIN);
    }

    // Obtener un usuario por id
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // Crear usuario
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody @Valid UserRequest request) {
        return service.create(request);
    }

    // Actualizar usuario
    @PutMapping("/{id}")
    public User update(@PathVariable Long id,
                       @RequestBody @Valid UserRequest request) {
        return service.update(id, request);
    }

    // Desactivar usuario (soft delete)
    @PatchMapping("/{id}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable Long id) {
        service.deactivateUser(id);
    }

    // Borrar usuario definitivamente
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
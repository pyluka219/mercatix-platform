package com.mercatix.userservice.service;

import com.mercatix.userservice.dto.UserRequest;
import com.mercatix.userservice.exception.ResourceNotFoundException;
import com.mercatix.userservice.model.User;
import com.mercatix.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public List<User> findActiveUsers() {
        return repo.findByActiveTrue();
    }

    public List<User> findActiveByRole(User.Role role) {
        return repo.findByRoleAndActiveTrue(role);
    }

    public User findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
    }

    public User create(UserRequest request) {
        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .role(request.role())
                .build();

        return repo.save(user);
    }

    public User update(Long id, UserRequest request) {
        User user = findById(id);
        user.setName(request.name());
        user.setEmail(request.email());
        user.setRole(request.role());
        return repo.save(user);
    }

    public void deactivateUser(Long id) {
        User user = findById(id);
        user.setActive(false);
        repo.save(user);
    }

    public void delete(Long id) {
        repo.delete(findById(id));
    }
}
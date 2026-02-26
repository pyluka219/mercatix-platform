package com.mercatix.userservice.repository;

import com.mercatix.userservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByActiveTrue();

    List<User> findByRoleAndActiveTrue(User.Role role);
}
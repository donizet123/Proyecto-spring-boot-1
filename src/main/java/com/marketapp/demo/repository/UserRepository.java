package com.marketapp.demo.repository;

import com.marketapp.demo.model.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByCorreoAndPassword(String correo, String password);
}

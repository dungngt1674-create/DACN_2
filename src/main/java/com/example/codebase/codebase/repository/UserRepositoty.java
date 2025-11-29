package com.example.codebase.codebase.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.codebase.codebase.entity.User;

@Repository
public interface UserRepositoty extends JpaRepository<User, String> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
    Optional<User> findByIdFE(String userIdFE);
}

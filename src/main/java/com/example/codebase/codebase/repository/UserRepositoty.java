package com.example.codebase.codebase.repository;

import com.example.codebase.codebase.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface  UserRepositoty extends JpaRepository<User, String> {

    Optional<User> findByUsername(String username);


    boolean existsByUsername(String username);
}

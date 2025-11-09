package com.example.codebase.codebase.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codebase.codebase.entity.InvalidateToken;

public interface InvalidTokenRepository extends JpaRepository<InvalidateToken, String> {}

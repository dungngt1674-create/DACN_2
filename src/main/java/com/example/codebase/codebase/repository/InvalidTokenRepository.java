package com.example.codebase.codebase.repository;

import com.example.codebase.codebase.entity.InvalidateToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvalidTokenRepository extends JpaRepository<InvalidateToken, String> {

}

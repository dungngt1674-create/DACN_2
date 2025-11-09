package com.example.codebase.codebase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.codebase.codebase.entity.Permission;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, String> {}

package com.example.codebase.codebase.service;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;

import com.example.codebase.codebase.dto.request.RoleRequest;
import com.example.codebase.codebase.dto.response.RoleResponse;

public interface RoleService {
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public RoleResponse create(RoleRequest request);

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<RoleResponse> getAll();

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String deteleRole(String name);
}

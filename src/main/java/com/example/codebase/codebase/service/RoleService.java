package com.example.codebase.codebase.service;

import java.util.List;

import com.example.codebase.codebase.dto.request.RoleRequest;
import com.example.codebase.codebase.dto.response.RoleResponse;

public interface RoleService {
    public RoleResponse create(RoleRequest request);

    public List<RoleResponse> getAll();

    public String deteleRole(String name);
}

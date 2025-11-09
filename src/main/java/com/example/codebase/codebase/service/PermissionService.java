package com.example.codebase.codebase.service;

import java.util.List;

import com.example.codebase.codebase.dto.request.PermissionRequest;
import com.example.codebase.codebase.dto.response.PermissionResponse;

public interface PermissionService {
    public PermissionResponse create(PermissionRequest request);

    public List<PermissionResponse> getAll();

    String deletePermission(String name);
}

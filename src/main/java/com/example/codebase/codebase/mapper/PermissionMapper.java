package com.example.codebase.codebase.mapper;

import org.mapstruct.Mapper;

import com.example.codebase.codebase.dto.request.PermissionRequest;
import com.example.codebase.codebase.dto.response.PermissionResponse;
import com.example.codebase.codebase.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}

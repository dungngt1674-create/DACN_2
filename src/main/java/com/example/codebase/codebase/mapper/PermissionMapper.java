package com.example.codebase.codebase.mapper;

import com.example.codebase.codebase.dto.request.PermissionRequest;
import com.example.codebase.codebase.dto.response.PermissionResponse;
import com.example.codebase.codebase.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse (Permission permission);
}

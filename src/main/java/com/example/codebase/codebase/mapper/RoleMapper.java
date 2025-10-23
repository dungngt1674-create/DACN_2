package com.example.codebase.codebase.mapper;

import com.example.codebase.codebase.dto.request.RoleRequest;
import com.example.codebase.codebase.dto.response.RoleResponse;
import com.example.codebase.codebase.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);


    RoleResponse toRoleResponse (Role role);
}

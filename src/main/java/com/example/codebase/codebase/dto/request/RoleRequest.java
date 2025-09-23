package com.example.codebase.codebase.dto.request;

import com.example.codebase.codebase.entity.Permission;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleRequest {
    String name ;
    String description;
    Set<String> permissions;
}

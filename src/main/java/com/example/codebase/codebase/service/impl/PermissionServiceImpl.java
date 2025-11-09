package com.example.codebase.codebase.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.codebase.codebase.dto.request.PermissionRequest;
import com.example.codebase.codebase.dto.response.PermissionResponse;
import com.example.codebase.codebase.entity.Permission;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.mapper.PermissionMapper;
import com.example.codebase.codebase.repository.PermissionRepository;
import com.example.codebase.codebase.service.PermissionService;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Service
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Data
public class PermissionServiceImpl implements PermissionService {

    PermissionRepository permissionRepository;

    //    ModelMapper mapper;

    PermissionMapper mapper;

    @Override
    public PermissionResponse create(PermissionRequest request) {
        Permission permission = mapper.toPermission(request);
        permissionRepository.save(permission);
        return mapper.toPermissionResponse(permission);
    }

    @Override
    public List<PermissionResponse> getAll() {
        List<Permission> list = permissionRepository.findAll();
        List<PermissionResponse> result = new ArrayList<>();
        for (Permission item : list) {
            PermissionResponse item1 = mapper.toPermissionResponse(item);
            result.add(item1);
        }
        return result;
    }

    @Override
    public String deletePermission(String name) {
        Permission permission = permissionRepository
                .findById(name)
                .orElseThrow(() -> new RuntimeException(ErrorCode.PERMISSION.getMessage()));
        permissionRepository.delete(permission);
        return "Successful";
    }
}

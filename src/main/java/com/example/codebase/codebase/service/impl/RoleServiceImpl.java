package com.example.codebase.codebase.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import com.example.codebase.codebase.exception.AppException;
import org.springframework.stereotype.Service;

import com.example.codebase.codebase.dto.request.RoleRequest;
import com.example.codebase.codebase.dto.response.RoleResponse;
import com.example.codebase.codebase.entity.Role;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.mapper.RoleMapper;
import com.example.codebase.codebase.repository.PermissionRepository;
import com.example.codebase.codebase.repository.RoleRepository;
import com.example.codebase.codebase.service.RoleService;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@Builder
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleServiceImpl implements RoleService {

    RoleRepository roleRepository;
    PermissionRepository permissionRepository;
    //    ModelMapper mapper;
    RoleMapper mapper;

    public RoleResponse create(RoleRequest request) {
        var role = mapper.toRole(request);
//        var permission = permissionRepository.findAllById(request.getPermissions());
//        if (permission.isEmpty()) {
//            throw new RuntimeException(ErrorCode.PERMISSION.getMessage());
//        }
//        role.setPermissions(new HashSet<>(permission));
        var response = roleRepository.save(role);
        return mapper.toRoleResponse(response);
    }

    public List<RoleResponse> getAll() {
        List<Role> list = roleRepository.findAll();
        ArrayList<RoleResponse> result = new ArrayList<>();
        for (Role item : list) {
            var procceditem = mapper.toRoleResponse(item);
            result.add(procceditem);
        }
        return result;
    }

    public String deteleRole(String name) {
        var role = roleRepository.findById(name).orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_EXISTED));
        roleRepository.deleteById(name);
        return "Successfull";
    }
}

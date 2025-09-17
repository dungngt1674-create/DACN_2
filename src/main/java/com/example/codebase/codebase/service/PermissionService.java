package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.PermissionRequest;
import com.example.codebase.codebase.dto.response.PermissionResponse;
import com.example.codebase.codebase.entity.Permission;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.repository.PermissionRepository;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Builder
////@NoArgsConstructor
//@AllArgsConstructor
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Data
public class PermissionService {

    PermissionRepository permissionRepository;

    ModelMapper mapper;

    public PermissionResponse create (PermissionRequest request) {
        Permission permission = mapper.map(request,Permission.class);
        permissionRepository.save(permission);
       return  mapper.map(permissionRepository.findById(permission.getName()),PermissionResponse.class);

    }

    public List<PermissionResponse> getAll(){
        List<Permission> list = permissionRepository.findAll();
        List<PermissionResponse> result = new ArrayList<>();
        for (Permission item: list){
          PermissionResponse  item1 = mapper.map(item,PermissionResponse.class);
          result.add(item1);
        }
        return result;
    }

    public  String deletePermission(String name){
        Permission permission = permissionRepository.findById(name).orElseThrow(() ->new RuntimeException(ErrorCode.PERMISSION.getMessage()));
        permissionRepository.delete(permission);
        return "Successful";
    }
}

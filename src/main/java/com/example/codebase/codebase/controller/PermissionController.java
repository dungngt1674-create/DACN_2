package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.PermissionRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.PermissionResponse;
import com.example.codebase.codebase.service.PermissionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/permission")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionController {
    PermissionService service;

    ModelMapper mapper;
    @PostMapping("create")
    public ApiResponse<PermissionResponse> createPermission (@RequestBody PermissionRequest request){
        PermissionResponse response = service.create(request);

        return ApiResponse.<PermissionResponse>builder()
                .result(response)
                .build();
    }

    @GetMapping("")
    public ApiResponse<List<PermissionResponse>> getAll (){
        List<PermissionResponse> list = service.getAll();
        return ApiResponse.<List<PermissionResponse>>builder()
                .result(list)
                .build();
    }

    @DeleteMapping("delete/{name}")
    public ApiResponse<String> deletePermission (@PathVariable String name){
        String result = service.deletePermission(name);
        return ApiResponse.<String>builder()
                .message(result)
                .build();
    }

}

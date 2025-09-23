package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.RoleRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.RoleResponse;
import com.example.codebase.codebase.service.RoleService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/role")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {

    RoleService service;

    @PostMapping("create")
    public ApiResponse<RoleResponse> createRole(@RequestBody RoleRequest request) {

        RoleResponse response = service.create(request);

        return ApiResponse.<RoleResponse>builder()
                .result(response)
                .build();
    }

    @GetMapping("")
    public ApiResponse<List<RoleResponse>> getAll() {
        var list = service.getAll();
        return ApiResponse.<List<RoleResponse>>builder()
                .result(list)
                .build();
    }

    @DeleteMapping("/delete/{name}")
    public ApiResponse<String> deleteRole(@PathVariable String name) {
        String result = service.deteleRole(name);
        return ApiResponse.
                <String>builder().message(result).build();
    }
}


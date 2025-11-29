package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.GroupRequest;
import com.example.codebase.codebase.dto.request.WalletRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.GroupResponse;
import com.example.codebase.codebase.dto.response.GroupResponse;
import com.example.codebase.codebase.entity.Group;
import com.example.codebase.codebase.service.GroupService;
import com.example.codebase.codebase.service.WalletService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/groups")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class GroupController {

    private GroupService service;

    @GetMapping("")
    public ApiResponse<List<GroupResponse>> getAllGroups() {
        List<GroupResponse> list = service.getAllGroups();
        ApiResponse<List<GroupResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }

    @PostMapping("")
    public ApiResponse<GroupResponse> createGroup(@RequestBody GroupRequest request) {
        GroupResponse wallet = service.createGroup(request);
        ApiResponse<GroupResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;
    }

    @GetMapping("{idFE}")
    public ApiResponse<GroupResponse> getGroupByIdFE(@PathVariable String idFE) {
        GroupResponse wallet = service.getGroudByIdFe(idFE);
        ApiResponse<GroupResponse> response = ApiResponse.<GroupResponse>builder().result(wallet).build();
        return response;
    }
    @PutMapping("{idFE}")
    public ApiResponse<GroupResponse> updateGroup(@PathVariable String idFE, @RequestBody GroupRequest request) {
        GroupResponse wallet = service.updateGroup(idFE, request);
        ApiResponse<GroupResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;

    }
    @DeleteMapping("{idFE}")
    public  ApiResponse<String> deleteGroup(@PathVariable String idFE) {
        String response = service.deleteGroup(idFE);
        return ApiResponse.<String>builder().message(response).build();
    }
}

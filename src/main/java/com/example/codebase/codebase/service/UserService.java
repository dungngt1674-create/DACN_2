package com.example.codebase.codebase.service;

import java.util.List;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.UserResponse;

public interface UserService {
    public String SignUp(UserRequest request);

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<UserResponse> getAll();

    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse getUserName(String username);

    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse updateUser(UserRequest request);

    public String deleteUser(String username);

    public UserResponse getInfor();
}

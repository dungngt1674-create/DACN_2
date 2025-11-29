package com.example.codebase.codebase.service;

import java.util.List;

import com.example.codebase.codebase.dto.response.WalletResponse;
import com.example.codebase.codebase.entity.Wallet;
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
    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse getInfor();

//    public List<WalletResponse> getWalletsByUserIdFE(String userIdFE);
}

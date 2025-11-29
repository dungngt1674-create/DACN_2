package com.example.codebase.codebase.controller;

import java.util.List;

import com.example.codebase.codebase.dto.response.WalletResponse;
import jakarta.validation.Valid;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.service.UserService;

import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserService service;

    @PostMapping("signup")
    public ApiResponse<String> signUp(@RequestBody @Valid UserRequest request) {
        String result = service.SignUp(request);
        ApiResponse response = new ApiResponse<>();
        response.setMessage(result);
        return response;
    }

    @GetMapping("")
    public ApiResponse<List<UserResponse>> getAll() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        log.info("Username:{}", authentication.getName());
        authentication.getAuthorities().forEach(grantedAuthority -> log.info(grantedAuthority.getAuthority()));
        List<UserResponse> list = service.getAll();
        ApiResponse response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }

    @GetMapping("{username}")
    public ApiResponse<UserResponse> getUserName(@PathVariable String username) {
        UserResponse response = service.getUserName(username);

        ApiResponse response1 = new ApiResponse<>();
        response1.setResult(response);
        return response1;
    }

    @PutMapping("")
    public ApiResponse<UserResponse> updateUser(@RequestBody @Valid UserRequest request) {
        UserResponse response = service.updateUser(request);
        ApiResponse response1 = new ApiResponse<>();
        response1.setResult(response);
        return response1;
    }

    @DeleteMapping("{username}")
    public ApiResponse<String> deleteUser(@PathVariable String username) {
        String response = service.deleteUser(username);
        ApiResponse response1 = new ApiResponse<>();
        response1.setMessage(response);
        return response1;
    }

    @GetMapping("/infor")
    public ApiResponse<UserResponse> getInfor() {
        UserResponse userResponse = service.getInfor();
        ApiResponse response = new ApiResponse<>();
        response.setResult(userResponse);
        return response;
    }

//    @GetMapping("/wallets/{userIdFE}")
//    public ApiResponse<List<WalletResponse>> getWalletsByUserIdFE(@PathVariable String userIdFE) {
//        List<WalletResponse> wallets = service.getWalletsByUserIdFE(userIdFE);
//        ApiResponse<List<WalletResponse>> response = new ApiResponse<>();
//        response.setResult(wallets);
//        return response;
//    }
}

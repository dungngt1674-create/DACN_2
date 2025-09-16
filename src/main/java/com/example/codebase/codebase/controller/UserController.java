package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.service.UserService;
import jakarta.validation.Valid;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user")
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


    @GetMapping("all")
    public ApiResponse<List<UserResponse>> getAll() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        log.info("Username:{}", authentication.getName());
        authentication.getAuthorities().forEach(grantedAuthority -> log.info(grantedAuthority.getAuthority()));
        List<UserResponse> list = service.getAll();
        ApiResponse response = new ApiResponse<>();
        response.setResult(list);
        return response;

    }

    @GetMapping("username")

    public ApiResponse<UserResponse> getUserName(@RequestParam(name = "name") String username) {
        UserResponse response = service.getUserName(username);

        ApiResponse response1 = new ApiResponse<>();
        response1.setResult(response);
        return response1;
    }

    @PutMapping("update")
    public ApiResponse<UserResponse> updateUser (@RequestBody @Valid UserRequest request){
        UserResponse response = service.updateUser(request);
        ApiResponse response1 = new ApiResponse<>();
        response1.setResult(response);
        return  response1;
    }

    @DeleteMapping("delete/{username}")
    public ApiResponse<String> deleteUser(@PathVariable String username){
        String response = service.deleteUser(username);
        ApiResponse response1 = new ApiResponse<>();
        response1.setMessage(response);
        return response1 ;
    }

    @GetMapping("/infor")
    public ApiResponse<UserResponse> getInfor(){
        UserResponse userResponse = service.getInfor();
        ApiResponse response = new ApiResponse<>();
        response.setResult(userResponse);
        return response;
    }

}

package com.example.codebase.codebase.service.impl;

import java.util.*;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.enums.Role;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.mapper.UserMapper;
import com.example.codebase.codebase.repository.RoleRepository;
import com.example.codebase.codebase.repository.UserRepositoty;
import com.example.codebase.codebase.service.UserService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {

    UserRepositoty repositoty;
    RoleRepository roleRepository;
    ModelMapper mapper;
    PasswordEncoder passwordEncoder;
    UserMapper umapper;

    @Override
    public String SignUp(UserRequest request) {
        if (repositoty.existsByUsername(request.getUsername())) {
            throw new AppException(ErrorCode.USER_EXIT);
        }
        //        User newuser = mapper.map(request,User.class);
        User newuser = umapper.toUser(request);
        newuser.setPassword(passwordEncoder.encode(newuser.getPassword()));

        HashSet<String> role = new HashSet<>();
        role.add(Role.USER.name());
        //        newuser.setRole(role);
        repositoty.save(newuser);
        return "Success";
    }

    //    public String Login (UserRequest request){
    //        User user = repositoty.findByUsername(request.getUsername())
    //                .orElseThrow(()-> new AppException(ErrorCode.USER_NOT_EXISTED));
    //
    //        if (passwordEncoder.matches(request.getPassword(),user.getPassword()));
    //    }

    //    @PreAuthorize("hasRole('ADMIN')")
    //    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Override
    public List<UserResponse> getAll() {
        List<User> list = repositoty.findAll();
        List<UserResponse> result = new ArrayList<UserResponse>();
        for (User item : list) {
            //            UserResponse response = mapper.map(item,UserResponse.class);
            UserResponse response = umapper.toUserResponse(item);
            result.add(response);
        }

        return result;
    }

    //    @PostAuthorize("returnObject.username == authentication.name")
    @Override
    public UserResponse getUserName(String username) {
        User user = repositoty.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("test");
        System.out.println(authentication.getName());
        //        return mapper.map(user,UserResponse.class);
        return umapper.toUserResponse(user);

        //
    }

    //    @PostAuthorize("returnObject.username == authentication.name")
    @Override
    public UserResponse updateUser(UserRequest request) {

        User user = repositoty
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Set<com.example.codebase.codebase.entity.Role> roles =
                new HashSet<>(roleRepository.findAllById(request.getRole()));
        user.setRole(roles);

        User newuser = repositoty.save(user);
        //        return mapper.map(newuser,UserResponse.class);
        return umapper.toUserResponse(newuser);
    }

    @Override
    public String deleteUser(String username) {
        User user = repositoty.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        repositoty.delete(user);
        return "Delete successfully";
    }

    @Override
    public UserResponse getInfor() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var username = authentication.getName();
        User user = repositoty
                .findByUsername(username)
                .orElseThrow(() -> new RuntimeException(ErrorCode.USER_NOT_EXISTED.getMessage()));

        //        return mapper.map(user, UserResponse.class);
        return umapper.toUserResponse(user);
    }
}

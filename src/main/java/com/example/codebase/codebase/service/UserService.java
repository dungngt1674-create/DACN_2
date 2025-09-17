package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.enums.Role;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.repository.UserRepositoty;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {

    UserRepositoty repositoty;
    ModelMapper mapper;
    PasswordEncoder passwordEncoder;
    public String SignUp (UserRequest request) {
        if (repositoty.existsByUsername(request.getUsername())) {
            throw new AppException(ErrorCode.USER_EXIT);
        }
        User newuser = mapper.map(request,User.class);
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


    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getAll() {
        List<User> list = repositoty.findAll();
        List<UserResponse> result = new ArrayList<UserResponse>();
        for( User item : list) {
            UserResponse response = mapper.map(item,UserResponse.class);
            result.add(response);
        }

        return result;
    }

    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse getUserName(String username) {
        User user = repositoty.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found"));
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("test");
        System.out.println(authentication.getName());
        return mapper.map(user,UserResponse.class);
//
    }

    public UserResponse updateUser(UserRequest request) {
        User user = repositoty.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        if (user.getPassword() != null) {
            user.setPassword(request.getPassword());
        }
        User newuser  = repositoty.save(user);
        return mapper.map(newuser,UserResponse.class);
    }

    public String deleteUser(String username) {
     User user = repositoty.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        repositoty.delete(user);
        return "Delete successfully";
    }

    public UserResponse getInfor() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        var username = authentication.getName();
        User user = repositoty.findByUsername(username).orElseThrow(() -> new RuntimeException(ErrorCode.USER_NOT_EXISTED.getMessage()));

        return mapper.map(user, UserResponse.class);
    }
}

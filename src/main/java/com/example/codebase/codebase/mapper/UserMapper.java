package com.example.codebase.codebase.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "role", ignore = true)
    User toUser(UserRequest request);

    UserResponse toUserResponse(User user);
}

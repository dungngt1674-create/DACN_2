package com.example.codebase.codebase.mapper;

import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel ="spring")
public interface UserMapper {
    @Mapping(target = "role", ignore = true)
    User toUser (UserRequest request);

    UserResponse toUserResponse (User user);
}

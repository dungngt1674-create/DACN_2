package com.example.codebase.codebase.mapper;

import com.example.codebase.codebase.dto.request.GroupRequest;
import com.example.codebase.codebase.dto.request.UserRequest;
import com.example.codebase.codebase.dto.response.GroupResponse;
import com.example.codebase.codebase.dto.response.UserResponse;
import com.example.codebase.codebase.entity.Group;
import com.example.codebase.codebase.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    @Mapping(target = "id", ignore = true)
    Group toGroup(GroupRequest request);

    GroupResponse toGroupResponse(Group group);
}

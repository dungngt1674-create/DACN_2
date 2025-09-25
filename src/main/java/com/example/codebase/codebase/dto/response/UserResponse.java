package com.example.codebase.codebase.dto.response;

import com.example.codebase.codebase.enums.Role;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    String username ;
//    String password;
    LocalDate dob;
    Set<RoleResponse> role;
}

package com.example.codebase.codebase.dto.response;

import com.example.codebase.codebase.enums.Role;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    String username ;
//    String password;
    LocalDate dob;
    Set<RoleResponse> role;
}

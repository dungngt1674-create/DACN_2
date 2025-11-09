package com.example.codebase.codebase.dto.response;

import java.time.LocalDate;
import java.util.Set;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
// @FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    String username;
    //    String password;
    LocalDate dob;
    Set<RoleResponse> role;
}

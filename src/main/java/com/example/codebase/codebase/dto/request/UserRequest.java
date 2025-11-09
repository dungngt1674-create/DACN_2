package com.example.codebase.codebase.dto.request;

import java.time.LocalDate;
import java.util.List;

import com.example.codebase.codebase.validation.DobConstraint;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    String username;
    //    @Size(min = 8, message = "UNVALID_PASSWORD")
    String password;

    @DobConstraint(min = 15, message = "INVALID_DOB")
    LocalDate dob;

    List<String> role;
}

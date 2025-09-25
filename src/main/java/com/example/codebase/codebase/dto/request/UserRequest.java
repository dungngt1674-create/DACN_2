package com.example.codebase.codebase.dto.request;

import com.example.codebase.codebase.validation.DobConstraint;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class UserRequest {
    String username;
//    @Size(min = 8, message = "UNVALID_PASSWORD")
    String password;

    @DobConstraint(min = 15, message = "INVALID_DOB")
    LocalDate dob;
    List<String> role;

}

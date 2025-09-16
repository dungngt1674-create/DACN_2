package com.example.codebase.codebase.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {
    String username;
    @Size(min = 8, message = "UNVALID_PASSWORD")
    String password;
}

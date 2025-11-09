package com.example.codebase.codebase.exception;

import org.springframework.http.HttpStatus;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
// @RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public enum ErrorCode {
    USER_NOT_EXISTED(1003, " User not found", HttpStatus.NOT_FOUND),
    UNVALID_PASSWORD(1002, "Password must be at least 8 characters", HttpStatus.BAD_REQUEST),
    UNCATEGORIES(9999, "Uncategories exception", HttpStatus.INTERNAL_SERVER_ERROR),

    UNAUTHENTICATD(401, "Unauthenticatd", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1004, "Unauthorized", HttpStatus.FORBIDDEN),
    PERMISSION(1005, "Permission hasn't existed", HttpStatus.NOT_FOUND),
    INVALID_DOB(1008, "Your age must be at least {min}", HttpStatus.BAD_REQUEST),
    ROLE(1006, "Role hasn't existed", HttpStatus.NOT_FOUND),
    USER_EXIT(1001, "User existed", HttpStatus.BAD_REQUEST);

    int code;
    String message;
    HttpStatus status;

    ErrorCode(int code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

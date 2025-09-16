package com.example.codebase.codebase.exception;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AppException extends RuntimeException{

    public AppException(ErrorCode error) {
        super(error.getMessage());
        this.errorCode = error;
    }
    ErrorCode errorCode;


}

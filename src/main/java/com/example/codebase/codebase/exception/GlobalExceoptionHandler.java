package com.example.codebase.codebase.exception;

import com.example.codebase.codebase.dto.response.ApiResponse;
import jakarta.validation.ConstraintViolation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.util.Map;
import java.util.Objects;

@ControllerAdvice
@Slf4j
public class GlobalExceoptionHandler {

    private static final String MIN_ATTRIBTUE = "min";
    @ExceptionHandler(value = RuntimeException.class)
    ResponseEntity<ApiResponse> handleException(RuntimeException e){
        ApiResponse response = new ApiResponse<>();
        response.setCode(ErrorCode.UNCATEGORIES.getCode());
        response.setMessage(ErrorCode.UNCATEGORIES.getMessage());
        return ResponseEntity.status(ErrorCode.UNCATEGORIES.getStatus()).body(response);
    }
    @ExceptionHandler(value = AppException.class)
    ResponseEntity<ApiResponse> handlingException(AppException exception) {
        ApiResponse response = new ApiResponse<>();
        response.setCode(exception.getErrorCode().getCode());
        response.setMessage(exception.getErrorCode().getMessage());
        return ResponseEntity.badRequest().body(response);
    }
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<ApiResponse> handlingMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        String enumkey = exception.getFieldError().getDefaultMessage();
        Map<String, Objects> attributes;
        ErrorCode errorCode = ErrorCode.valueOf(enumkey);
        ApiResponse response = new ApiResponse();

        var constraint = exception.getBindingResult().getAllErrors().getFirst().unwrap(ConstraintViolation.class);
         attributes = constraint.getConstraintDescriptor().getAttributes();

        log.info(attributes.toString());

        response.setCode(errorCode.getCode());
//        response.setMessage(errorCode.getMessage());
        response.setMessage(Objects.nonNull(attributes)?
                mapAttribute(errorCode.getMessage(), attributes) :
                        errorCode.getMessage()
                );
        return ResponseEntity.badRequest().body(response);
    }
    @ExceptionHandler(value = AuthorizationDeniedException.class)
    ResponseEntity<ApiResponse> handlingAccessDenied(AuthorizationDeniedException e){
        return ResponseEntity.status(ErrorCode.UNAUTHORIZED.getStatus()).body(
                ApiResponse.builder()
                        .code(ErrorCode.UNAUTHORIZED.getCode())
                        .message(ErrorCode.UNAUTHORIZED.getMessage())
                        .build()
        );
    }

    private String mapAttribute (String message, Map<String, Objects > attributes ) {

        String minValue = String.valueOf(attributes.get(MIN_ATTRIBTUE));

        return message.replace("{" + MIN_ATTRIBTUE + "}", minValue );
    }
}

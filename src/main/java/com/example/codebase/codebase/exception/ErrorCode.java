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
    UNAUTHENTICATD(401, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1004, "Unauthorized", HttpStatus.FORBIDDEN),
    PERMISSION(1005, "Permission hasn't existed", HttpStatus.NOT_FOUND),
    USER_EXIT(1001, "User existed", HttpStatus.BAD_REQUEST),
//    ==== DOB==
    INVALID_DOB(1008, "Your age must be at least {min}", HttpStatus.BAD_REQUEST),
//    ==== ROLE ==
    ROLE_NOT_EXISTED(1006, "Role hasn't existed", HttpStatus.NOT_FOUND),
//    === Wallet
    WALLET_NOT_EXISTED(1009, "Wallet hasn't existed",HttpStatus.NOT_FOUND),
    WALLET_EXISTED(1010, "Wallet  existed",HttpStatus.NOT_FOUND),
//   === Group
    GROUP_EXISTED(1011, "Group existed", HttpStatus.NOT_FOUND),
    GROUP_NOT_EXISTED(1012, "Group hasn't existed", HttpStatus.BAD_REQUEST),
//    == Category
    CATEGORY_NOT_EXISTED(1013, "Category hasn't existed", HttpStatus.NOT_FOUND),
    CATEGORY_EXISTED(1014, "Category existed", HttpStatus.BAD_REQUEST),
    TRANSACTION_EXISTED(1015, "Transaction existed", HttpStatus.BAD_REQUEST),
    TRANSACTION_NOT_EXISTED(1016, "Transaction not existed", HttpStatus.BAD_REQUEST),
// Lỗi file excel
    EXCEL_ERROR(1017, "Error in excel file", HttpStatus.BAD_REQUEST)
    ;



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

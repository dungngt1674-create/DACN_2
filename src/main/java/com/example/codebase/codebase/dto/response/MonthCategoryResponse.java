package com.example.codebase.codebase.dto.response;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.Set;

@Data
//@FieldDefaults(level = AccessLevel.PRIVATE)
public class MonthCategoryResponse {
    String categoryName;
    Double totalAmount;
    // ⭐ BẮT BUỘC: Constructor dành cho JPQL
    public MonthCategoryResponse(String categoryName, Double totalAmount) {
        this.categoryName = categoryName;
        this.totalAmount = totalAmount;
    }
}

package com.example.codebase.codebase.controller;

import com.example.codebase.codebase.dto.request.CategoryRequest;
import com.example.codebase.codebase.dto.request.GroupRequest;
import com.example.codebase.codebase.dto.response.ApiResponse;
import com.example.codebase.codebase.dto.response.CategoryResponse;
import com.example.codebase.codebase.dto.response.GroupResponse;
import com.example.codebase.codebase.entity.Category;
import com.example.codebase.codebase.service.CategoryService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CategoryController {

     CategoryService service;

    @GetMapping("")
    public ApiResponse<List<CategoryResponse>> getAllGroups() {
        List<CategoryResponse> list = service.getAllCategories();
        ApiResponse<List<CategoryResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }
    @GetMapping("/group/{groupIdFE}")
    public ApiResponse<List<CategoryResponse>> getCategoriesByGroupIdFE(@PathVariable String groupIdFE){
        List<CategoryResponse> list = service.getCategoriesByGroupIdFE(groupIdFE);
        ApiResponse<List<CategoryResponse>> response = new ApiResponse<>();
        response.setResult(list);
        return response;
    }
    @PostMapping("")
    public ApiResponse<CategoryResponse> createGroup(@RequestBody CategoryRequest request) {
        CategoryResponse wallet = service.createCategory(request);
        ApiResponse<CategoryResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;
    }

    @GetMapping("{idFE}")
    public ApiResponse<CategoryResponse> getGroupByIdFE(@PathVariable String idFE) {
        CategoryResponse wallet = service.getCategoryByIdFE(idFE);
        ApiResponse<CategoryResponse> response = ApiResponse.<CategoryResponse>builder().result(wallet).build();
        return response;
    }
    @PutMapping("{idFE}")
    public ApiResponse<CategoryResponse> updateCategory(@PathVariable String idFE, @RequestBody CategoryRequest request) {
        CategoryResponse wallet = service.updateCategory(idFE, request);
        ApiResponse<CategoryResponse> response = new ApiResponse<>();
        response.setResult(wallet);
        return response;

    }
    @DeleteMapping("{idFE}")
    public  ApiResponse<String> deleteGroup(@PathVariable String idFE) {
        String response = service.deleteCategory(idFE);
        return ApiResponse.<String>builder().message(response).build();
    }
}

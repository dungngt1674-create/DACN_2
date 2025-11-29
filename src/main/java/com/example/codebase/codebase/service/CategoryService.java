package com.example.codebase.codebase.service;

import com.example.codebase.codebase.dto.request.CategoryRequest;
import com.example.codebase.codebase.dto.response.CategoryResponse;
import com.example.codebase.codebase.entity.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryService {

    // Lấy tất cả category
    List<CategoryResponse> getAllCategories();

    // Lấy category theo id
    CategoryResponse getCategoryByIdFE(String id);

    // Tạo mới category
    CategoryResponse createCategory(CategoryRequest category);

    // Cập nhật category
    CategoryResponse updateCategory(String idFE, CategoryRequest category);

    // Xóa category
    String deleteCategory(String idFe);
    // Lấy category theo group idFE
    List<CategoryResponse> getCategoriesByGroupIdFE(String group);
}
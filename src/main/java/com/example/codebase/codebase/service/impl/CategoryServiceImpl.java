package com.example.codebase.codebase.service.impl;

import com.example.codebase.codebase.dto.request.CategoryRequest;
import com.example.codebase.codebase.dto.response.CategoryResponse;
import com.example.codebase.codebase.dto.response.GroupResponse;
import com.example.codebase.codebase.entity.Category;
import com.example.codebase.codebase.entity.Group;
import com.example.codebase.codebase.exception.AppException;
import com.example.codebase.codebase.exception.ErrorCode;
import com.example.codebase.codebase.mapper.CategoryMapper;
import com.example.codebase.codebase.repository.CategoryRepository;
import com.example.codebase.codebase.repository.GroupRepository;
import com.example.codebase.codebase.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = lombok.AccessLevel.PRIVATE)
public class CategoryServiceImpl implements CategoryService {

    CategoryRepository categoryRepository;
    CategoryMapper mapper;
    GroupRepository groupRepository;
    @Override
    public List<CategoryResponse> getAllCategories() {
        List<Category> list = categoryRepository.findAll();
        List<CategoryResponse> responses = list.stream().map(
                category -> {
                    CategoryResponse dto = mapper.toCategoryResponse(category);
                    dto.setGroupIdFE(category.getGroup().getIdFE());
                    return dto;

                } ).toList();
        return  responses;
    }

    @Override
    public CategoryResponse getCategoryByIdFE(String idFE) {
        var group = categoryRepository.findByIdFE(idFE).orElseThrow(() -> new AppException(ErrorCode.GROUP_NOT_EXISTED));
        CategoryResponse response = mapper.toCategoryResponse(group);
        response.setGroupIdFE(group.getGroup().getIdFE());
        return response;
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest category) {
        if (categoryRepository.existsByCategoryname(category.getCategoryname())) {
            throw new AppException(ErrorCode.CATEGORY_EXISTED);
        }
        var category1 = mapper.toCategory(category);

        var group = groupRepository.findByIdFE(category.getGroupIdFE())
                .orElseThrow(() -> new AppException(ErrorCode.GROUP_NOT_EXISTED));

        category1.setGroup(group);
        category1.setIdFE(category1.getCategoryname() + new Date().toString() );

        categoryRepository.save(category1);
        var newCategory = categoryRepository.findByIdFE(category1.getIdFE()).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        CategoryResponse response = mapper.toCategoryResponse(newCategory);
        response.setGroupIdFE(newCategory.getGroup().getIdFE());
        return response;
    }

    @Override
    public CategoryResponse updateCategory(String idFE, CategoryRequest category) {
        var existingCategory = categoryRepository.findByIdFE(idFE)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        existingCategory.setCategoryname(category.getCategoryname());
        CategoryResponse response = mapper.toCategoryResponse(categoryRepository.save(existingCategory));
        var group = groupRepository.findByIdFE(category.getGroupIdFE())
                .orElseThrow(() -> new AppException(ErrorCode.GROUP_NOT_EXISTED));
        existingCategory.setGroup(group);
        return response;

    }

    @Override
    public String deleteCategory(String idFE) {
        var category = categoryRepository.findByIdFE(idFE).orElseThrow(() -> new AppException(ErrorCode.WALLET_NOT_EXISTED));
        categoryRepository.delete(category);
        return "Delete successfully";
    }
    @Override
    public List<CategoryResponse> getCategoriesByGroupIdFE(String groupIdFE) {
        var group = groupRepository.findByIdFE(groupIdFE)
                .orElseThrow(() -> new AppException(ErrorCode.GROUP_NOT_EXISTED));
//        List<Category> categories = categoryRepository.findAll().stream()
//                .filter(category -> category.getGroup().getIdFE().equals(groupIdFE))
//                .toList();
        List<Category> categories = categoryRepository.findByGroup(group);
        List<CategoryResponse> responses = categories.stream().map(
                category -> {
                    CategoryResponse dto = mapper.toCategoryResponse(category);
                    dto.setGroupIdFE(category.getGroup().getIdFE());
                    return dto;
                } ).toList();
        return responses;
    }
}
package com.example.codebase.codebase.mapper;

import com.example.codebase.codebase.dto.request.CategoryRequest;
import com.example.codebase.codebase.dto.response.CategoryResponse;
import com.example.codebase.codebase.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    // Map từ RequestDTO sang Entity
    // Ignore group, sẽ set group trong service bằng repository
    @Mapping(target = "group", ignore = true)
    Category toCategory(CategoryRequest requestDTO);

    // Map từ Entity sang ResponseDTO


    CategoryResponse toCategoryResponse(Category category);
}

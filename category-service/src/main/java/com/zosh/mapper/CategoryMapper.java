package com.zosh.mapper;

import com.zosh.DTO.CategoryRequestDto;
import com.zosh.DTO.CategoryResponseDto;
import com.zosh.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category categoryRequestDtoToCategory(CategoryRequestDto categoryRequestDto) {
        Category category = new Category();
        category.setImages(categoryRequestDto.getImages());
        category.setName(categoryRequestDto.getName());
        category.setSaloonId(categoryRequestDto.getSaloonId());
        return category;
    }

    public CategoryResponseDto categoryToCategoryResponseDto(Category category) {
        CategoryResponseDto categoryResponse = new CategoryResponseDto();
        categoryResponse.setId(category.getId());
        categoryResponse.setName(category.getName());
        categoryResponse.setImages(category.getImages());
        categoryResponse.setSaloonId(category.getSaloonId());
        return categoryResponse;
    }
}
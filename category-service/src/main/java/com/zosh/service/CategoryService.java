package com.zosh.service;

import com.zosh.DTO.CategoryRequestDto;
import com.zosh.DTO.CategoryResponseDto;
import com.zosh.mapper.CategoryMapper;
import com.zosh.model.Category;
import com.zosh.repository.CategoryRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }


    //...1 -- categoryController
    public CategoryResponseDto getCategories(Long id) {

       Category category =  categoryRepository.findById(id)
               .orElseThrow(()->new RuntimeException("Category with Id "+id+" not found."));

       return categoryMapper.categoryToCategoryResponseDto(category);

    }

    //...2 -- categoryController
    public List<CategoryResponseDto> getAllCategoriesById(Long id) {

        List<Category> categoryList = categoryRepository.findBySaloonId(id);
        return categoryList.stream()
                .map((category)->categoryMapper.categoryToCategoryResponseDto(category))
                .toList();
    }


    //Owner ...1   we need to work on this later when we get saloon id from request
    public CategoryResponseDto saveCategory(CategoryRequestDto categoryRequestDto) {

        Category category = categoryMapper.categoryRequestDtoToCategory(categoryRequestDto);
        categoryRepository.save(category);

        return categoryMapper.categoryToCategoryResponseDto(category);
    }


    //Owner ...2
    public String deleteCategoryById(Long id,Long SaloonId) {
        Category category = categoryRepository.findById(id).orElseThrow(()->new RuntimeException("Category with Id "+id+" not found."));

        if(!category.getSaloonId().equals(SaloonId)) {
            throw new RuntimeException("SaloonId not match");
        }

        categoryRepository.delete(category);

        return "Category with Id "+id+" deleted successfully";
    }
}

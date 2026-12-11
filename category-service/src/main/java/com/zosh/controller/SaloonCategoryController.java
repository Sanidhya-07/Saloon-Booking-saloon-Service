package com.zosh.controller;

import com.zosh.DTO.CategoryRequestDto;
import com.zosh.DTO.CategoryResponseDto;
import com.zosh.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories/saloon-owner")
public class SaloonCategoryController {

    @Autowired
    private CategoryService  categoryService;

    @PostMapping("/create")
    public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody CategoryRequestDto categoryRequestDto){
        CategoryResponseDto response = categoryService.saveCategory(categoryRequestDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}/{saloonId}")
    public String deleteCategory(@PathVariable Long id ,  @PathVariable Long saloonId) {
        return categoryService.deleteCategoryById(id,saloonId);
    }
 }

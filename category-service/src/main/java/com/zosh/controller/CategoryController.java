package com.zosh.controller;

import com.zosh.DTO.CategoryResponseDto;
import com.zosh.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    //category ID...1
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> getCategories(@PathVariable Long id){

        CategoryResponseDto categoryResp = categoryService.getCategories(id);
        return ResponseEntity.ok().body(categoryResp);

    }

    //...2
    @GetMapping("/saloon/{id}")
    public ResponseEntity<List<CategoryResponseDto>> getAllCategoriesBySaloon(@PathVariable Long id){
        List<CategoryResponseDto> categoryList = categoryService.getAllCategoriesById(id);
        return ResponseEntity.ok().body(categoryList);
    }


}

package com.claujulian.etalent.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.claujulian.etalent.model.Category;
import com.claujulian.etalent.service.CategoryService;

@RestController 
@RequestMapping("/categories") 
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category c) {
        Category newCategory = categoryService.createCategory(c);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCategory); // 201
    }

    @GetMapping
    public ResponseEntity<List<Category>> listCategories() {
        return ResponseEntity.ok(categoryService.categoriesAll()); // 200
    }
}

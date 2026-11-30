package com.claujulian.etalent.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.claujulian.etalent.model.Category;
import com.claujulian.etalent.repository.CategoryRepository;

@Service 
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // GET /categorias
    public List<Category> categoriesAll() {
        return categoryRepository.findAll();
    }
}

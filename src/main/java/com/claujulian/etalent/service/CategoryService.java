package com.claujulian.etalent.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.claujulian.etalent.exception.DupplicateProductException;
import com.claujulian.etalent.model.Category;
import com.claujulian.etalent.repository.CategoryRepository;

@Service 
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // POST
    public Category createCategory(Category category){
        if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
            throw new DupplicateProductException("Ya existe la categoria con el nombre " + category.getName());
        }
        category.setId(0);
        category.setName(category.getName());
        return categoryRepository.save(category);
    }
    // GET /categorias
    public List<Category> categoriesAll() {
        return categoryRepository.findAll();
    }
}

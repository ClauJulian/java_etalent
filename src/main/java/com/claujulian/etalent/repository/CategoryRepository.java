package com.claujulian.etalent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.claujulian.etalent.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer>{

    boolean existsByNameIgnoreCase(String name);
} 

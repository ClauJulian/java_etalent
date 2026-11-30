package com.claujulian.etalent.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.claujulian.etalent.dto.ProductWithCategory;
import com.claujulian.etalent.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByCategoryName(String name);

    @Query("SELECT SUM(p.price * p.stock) FROM Product p")
    BigDecimal inventarioValue();

    @Query("SELECT new com.claujulian.etalent.dto.ProductWithCategory(p.id, p.name, p.price, p.stock, c.name) "
            + "FROM Product p JOIN p.category c")
    List<ProductWithCategory> listWithCategory();

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, int id);
} 

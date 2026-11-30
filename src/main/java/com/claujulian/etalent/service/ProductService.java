package com.claujulian.etalent.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.claujulian.etalent.dto.ProductWithCategory;
import com.claujulian.etalent.exception.DupplicateProductException;
import com.claujulian.etalent.exception.ProductNotFoundException;
import com.claujulian.etalent.model.Category;
import com.claujulian.etalent.model.Product;
import com.claujulian.etalent.repository.CategoryRepository;
import com.claujulian.etalent.repository.ProductRepository;
import com.claujulian.etalent.util.Validator;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public Product saveProduct(Product p) {
        Validator.validateName(p.getName());
        Validator.validatePrice(p.getPrice());
        Validator.validateStock(p.getStock());

        if (productRepository.existsByNameIgnoreCase(p.getName())) {
            throw new DupplicateProductException("Ya existe un producto con el nombre " + p.getName());
        }
        p.setId(0);
        p.setCategory(getCategory(p));
        return productRepository.save(p);
    }

    public List<Product> listAll() {
        return productRepository.findAll();
    }

    public Product getProductById(int id) {
        Optional<Product> result = productRepository.findById(id);
        if (result.isEmpty()) {
            throw new ProductNotFoundException("No se encontró un producto con el id " + id);
        }
        return result.get();
    }

    public Product updateProduct(int id, Product data) {
        Product p = getProductById(id);

        Validator.validateName(data.getName());
        Validator.validatePrice(data.getPrice());
        Validator.validateStock(data.getStock());

        if (productRepository.existsByNameIgnoreCaseAndIdNot(data.getName(), id)) {
            throw new DupplicateProductException("Ya existe un producto con el nombre " + data.getName());
        }

        p.setName(data.getName());
        p.setPrice(data.getPrice());
        p.setStock(data.getStock());
        p.setCategory(getCategory(data));

        return productRepository.save(p);
    }

    public void deleteProduct(int id) {
        Product p = getProductById(id);
        productRepository.delete(p);
    }

    public List<Product> productsByCategory(String category) {
        return productRepository.findByCategoryName(category);
    }

    private Category getCategory(Product p) {
        if (p.getCategory() == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
        int idCategory = p.getCategory().getId();
        Optional<Category> result = categoryRepository.findById(idCategory);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("No existe la categoría con id " + idCategory);
        }
        return result.get();
    }

    public List<Product> productByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    public BigDecimal calculateInventoryValue() {
        BigDecimal value = productRepository.inventoryValue();
        if (value == null) {
            return BigDecimal.ZERO;
        }
        return value;
    }

    public List<ProductWithCategory> productsWithCategory() {
        return productRepository.listWithCategory();
    }

    public void updateStock(Product p, int q) {
        p.setStock(p.getStock() - q);
        productRepository.save(p);
    }

}
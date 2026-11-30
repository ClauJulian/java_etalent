package com.claujulian.etalent.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.claujulian.etalent.model.Product;
import com.claujulian.etalent.service.ProductService;
import com.claujulian.etalent.dto.ProductWithCategory;

@RestController
@RequestMapping("/products") 
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    //GET ( /products )
    @GetMapping
    public ResponseEntity<List<Product>> listProduct() {
        return ResponseEntity.ok(productService.listAll()); // 200
    }


    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> productByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.productsByCategory(category)); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> productById(@PathVariable int id) {
        return ResponseEntity.ok(productService.getProductById(id)); // 200
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product p) {
        Product nuevo = productService.saveProduct(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); // 201
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product data) {
        return ResponseEntity.ok(productService.updateProduct(id, data)); // 200
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build(); // 204
    }

    @GetMapping(params = "name")
    public ResponseEntity<List<Product>> productByName(@RequestParam String name) {
        return ResponseEntity.ok(productService.productByName(name));
    }

    // GET /productos/valor-inventario
    @GetMapping("/value-inventory")
    public ResponseEntity<BigDecimal> valueInventory() {
        return ResponseEntity.ok(productService.calculateInventoryValue());
    }

    // GET /products/with-category
    @GetMapping("/with-category")
    public ResponseEntity<List<ProductWithCategory>> productsWithCategory() {
        return ResponseEntity.ok(productService.productsWithCategory());
    }

}
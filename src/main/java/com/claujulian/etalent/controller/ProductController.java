package com.claujulian.etalent.controller;


import com.claujulian.etalent.model.Product;
import com.claujulian.etalent.service.ProductService;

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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> listar() {
        return ResponseEntity.ok(productService.listaProducto());
    }

   /*  @GetMapping("/{id}")
    public ResponseEntity<Product> obtener(@PathVariable int id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }*/

    // POST /productos -> @RequestBody convierte el JSON del cuerpo en un Producto.
    @PostMapping
    public ResponseEntity<Product> crear(@RequestBody Product p) {
        Product nuevo = productService.creaProducto(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}") // PUT /productos/{id} -> actualiza un producto existente
    public ResponseEntity<Product> actualizar(@PathVariable int id, @RequestBody Product p) {
        return ResponseEntity.ok(productService.actualizaProducto(id, p));
    }

    @DeleteMapping("/{id}") // DELETE /productos/{id} -> elimina un producto existente
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        productService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

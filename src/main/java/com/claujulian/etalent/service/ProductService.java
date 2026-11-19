package com.claujulian.etalent.service;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Service;

import com.claujulian.etalent.exception.InvalidProductException;
import com.claujulian.etalent.exception.ProductNotFoundException;
import com.claujulian.etalent.model.Product;

@Service
public class ProductService {
    private final Scanner scanner = new Scanner(System.in);
    private final List<Product> productos = new ArrayList<>();
    private int siguienteId = 1;
    
    // Crea Producto
    public Product creaProducto(Product producto) {
    try{
        validarDatos(nombre, stock, precio);


        Product product = new Product(siguienteId++, nombre, stock, precio);
        productos.add(product);

    }catch (InputMismatchException e) {
        scanner.nextLine(); 
        System.out.println("\nError: debe ingresar un valor numérico válido.");
    } catch (InvalidProductException e) {
        System.out.println("\nError: " + e.getMessage());
    }     
    }

    // Elimina Producto por Nombre
    public void eliminaProducto(String nombre) {
        try {
        Product product = buscarProductoPorNombre(nombre);
        productos.remove(product);
        System.out.println("\nProducto eliminado correctamente.");
        } catch (ProductNotFoundException e){
        System.out.println("\nError: " + e.getMessage());
        }
    }

    

    // Busca Producto por Nombre
    public Product buscarProductoPorId(int id) throws ProductNotFoundException {        
        
        for (Product product : productos) {
            if (product.getId().equals(id)) {
                return product;
            }
        }
        throw new ProductNotFoundException(nombre);
    }

    // Modificar Producto Por Nombre
    public void actualizaProducto(int id, Product p) {
        try{
        Product product = buscarProductoPorId(id);

        System.out.println("\nIngrese el nuevo stock:");
        Integer nuevoStock = scanner.nextInt();
        scanner.nextLine();

        System.out.println("\nIngrese el nuevo precio:");
        Double nuevoPrecio = scanner.nextDouble();
        scanner.nextLine();

        validarDatos(product.getNombre(), nuevoStock, nuevoPrecio);
        
        product.setStock(nuevoStock);
        product.setPrecio(nuevoPrecio);

        System.out.println("\nProducto modificado correctamente.");
    
    } catch (ProductNotFoundException | InvalidProductException e) {
        System.out.println("\nError: " + e.getMessage());
    } catch (InputMismatchException e) {
        scanner.nextLine();
        System.out.println("\nError: debe ingresar un valor numérico válido.");
    }
    }

    // Lista Productos
    public void listaProducto() {
        if (productos.isEmpty()) {
            System.out.println("\nNo hay productos registrados.");
            return;
        }
    
        System.out.println("\n===== LISTADO DE PRODUCTOS =====");
    
        for (Product product : productos) {
            System.out.println(product);
        }
    }

     // Validaciones reutilizables
     private void validarDatos(String nombre, Integer stock, Double precio) throws InvalidProductException {
        if (nombre == null || nombre.isEmpty()) {
            throw new InvalidProductException("El nombre no puede estar vacío.");
        }
        if (stock < 0) {
            throw new InvalidProductException("El stock no puede ser negativo.");
        }
        if (precio < 0) {
            throw new InvalidProductException("El precio no puede ser negativo.");
        }
    }
}

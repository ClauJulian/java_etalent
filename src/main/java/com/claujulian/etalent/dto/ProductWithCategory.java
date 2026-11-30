package com.claujulian.etalent.dto;

import java.math.BigDecimal;

public class ProductWithCategory {
    private int id;
    private String name;
    private BigDecimal price;
    private int stock;
    private String category;

    public ProductWithCategory(int id, String name, BigDecimal price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return name;
    }

    public BigDecimal getPrecio() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategoria() {
        return category;
    }
}

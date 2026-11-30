package com.claujulian.etalent.dto;

import java.math.BigDecimal;

public class OrderLineResponse {
    private int productId;
    private String product;
    private int quantity;
    private BigDecimal price;
    private BigDecimal subtotal;

    public OrderLineResponse(int productId, String product, int quantity,
            BigDecimal price, BigDecimal subtotal) {
        this.productId = productId;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.subtotal = subtotal;
    }

    public int getProductId() {
        return productId;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }
}

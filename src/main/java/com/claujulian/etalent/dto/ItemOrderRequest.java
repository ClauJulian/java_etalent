package com.claujulian.etalent.dto;

public class ItemOrderRequest {
    private int productId;
    private int quantity;

    public ItemOrderRequest() {
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setquantity(int quantity) {
        this.quantity = quantity;
    }
}

package com.claujulian.etalent.dto;

import java.util.List;

public class OrderRequest {
    private List<ItemOrderRequest> items;

    public OrderRequest() {
    }

    public List<ItemOrderRequest> getItems() {
        return items;
    }

    public void setItems(List<ItemOrderRequest> items) {
        this.items = items;
    }
}

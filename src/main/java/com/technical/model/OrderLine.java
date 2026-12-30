package com.technical.model;

public class OrderLine {
    private int productId;
    private int quantity;

    public OrderLine(Integer productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getProductId(){
        return productId;
    }

    public int getQuantity(){
        return quantity;
    }
}

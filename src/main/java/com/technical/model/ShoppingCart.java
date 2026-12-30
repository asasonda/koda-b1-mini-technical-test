
// question 3

package com.technical.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShoppingCart extends CardItem {
    private long totalPrice;

    public ShoppingCart(Product product, int quantity, long totalPrice){
        super(product, quantity);
        this.totalPrice = totalPrice;
    }

    @Override
    public boolean addItem(Product product, int quantity){
        cardItems.add(product, quantity);
        totalPrice = product.getPrice() * quantity;
        return true;
    }

    public long getTotalPrice(){
        return totalPrice;
    }
}
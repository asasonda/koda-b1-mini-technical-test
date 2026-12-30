
// question 3 

package com.technical.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CardItem {
    private Product product;
    private int quantity;

    public CardItem(Product product, int quantity) {
        if(quantity < 0){
            throw new IllegalArgumentException("quantity tidak boleh negatif");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public void increaseQuantity(int quantity){
        this.quantity += quantity;
    }

    public long getSubTotal(){
        return product.getPrice() * quantity;
    }
}

// question 3 

package com.technical.model;

import java.util.ArrayList;
import java.util.List;

public abstract class CardItem {
    private Product product;
    private int quantity;
    public List<CardItem> cardItems = new ArrayList<>();

    public CardItem(Product product, int quantity) {
        if(quantity < 0){
            throw new IllegalArgumentException("quantity tidak boleh negatif");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public abstract boolean addItem(Product product, int quantity);
}

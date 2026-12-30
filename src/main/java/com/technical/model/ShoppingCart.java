
// question 3

package com.technical.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppingCart {
    
    private Map<Long, CardItem> items = new HashMap<>();

    public void addItem(Product product, int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if(items.containsKey(product.getId())){
            items.get(product.getId()).increaseQuantity(quantity);
        }
        else{
            items.put(product.getId(), new CardItem(product, quantity));
        }
        
    }

    public void removeItem(long productId){
        items.remove(productId);
    }

    public long getTotalPrice(){
        return items.values().stream().mapToLong(CardItem::getSubTotal).sum();
    }
}
package com.technical.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    private Map<Integer, Integer> stock;

    public Inventory(Map<Integer, Integer> initialStock) {
        this.stock = new HashMap<>(initialStock);
    }

    public boolean processOrder(List<OrderLine> items){
        if(items == null || items.isEmpty()){
            return false;
        }

        Map<Integer, Integer> requestedItems = new HashMap<>();
        for(OrderLine item : items){
            if(item == null || item.getQuantity() <= 0){
                return false;
            }

            int productId = item.getProductId();

            if(!stock.containsKey(productId)){
                return false;
            }

            requestedItems.merge(productId, item.getQuantity(), Integer::sum);
        }

        for(Map.Entry<Integer, Integer> entry : requestedItems.entrySet()){
            int productId = entry.getKey();
            int requestedQuantity = entry.getValue();

            if(stock.get(productId) < requestedQuantity){
                return false;
            }
        }

        for(Map.Entry<Integer, Integer> entry : requestedItems.entrySet()){
            int productId = entry.getKey();
            int requestedQuantity = entry.getValue();

            stock.put(productId, stock.get(productId) - requestedQuantity);
        }

        return true;
    }

    public int getStock(int productId){
        return stock.getOrDefault(productId, 0);
    }
}

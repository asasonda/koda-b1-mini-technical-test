
// QUESTION 3

package com.technical.model;

public class Product {
    private long id;
    private String name;
    private long price;

    public Product(long id, String name, long price) {
        if(price < 0 ){
            throw new IllegalArgumentException("price tidak boleh kurang dari 0");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public long getPrice(){
        return price;
    }

    public String getName(){
        return name;
    }

    public long getId(){
        return id;
    }
}

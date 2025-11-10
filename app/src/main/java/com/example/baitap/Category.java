package com.example.baitap;

import java.util.List;

public class Category {
    private String name;
    private int imageResourceId;
    private List<Product> products;

    public Category(String name, int imageResourceId, List<Product> products) {
        this.name = name;
        this.imageResourceId = imageResourceId;
        this.products = products;
    }

    public Category(String name, List<Product> products) {
        this.name = name;
        this.products = products;
    }

    public String getName() {
        return name;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public List<Product> getProducts() {
        return products;
    }
}

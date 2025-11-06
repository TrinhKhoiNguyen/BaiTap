package com.example.baitap;

import java.io.Serializable;

public class Product implements Serializable {
    private String name;
    private String description;
    private int imageResourceId;
    private double price;
    private String size;
    private String color;
    private String category;

    public Product(String name, String description, int imageResourceId, double price, String size, String color, String category) {
        this.name = name;
        this.description = description;
        this.imageResourceId = imageResourceId;
        this.price = price;
        this.size = size;
        this.color = color;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public double getPrice() {
        return price;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getCategory() {
        return category;
    }
}

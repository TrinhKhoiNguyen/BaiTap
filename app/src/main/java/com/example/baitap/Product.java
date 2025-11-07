package com.example.baitap;

import java.io.Serializable;

public class Product implements Serializable {
    private long id;
    private String name;
    private String description;
    private int imageResourceId;
    private double price;
    private String size;
    private String color;
    private String category;

    // Constructor updated to include id
    public Product(long id, String name, String description, int imageResourceId, double price, String size, String color, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageResourceId = imageResourceId;
        this.price = price;
        this.size = size;
        this.color = color;
        this.category = category;
    }

    // Getter for the new id field
    public long getId() {
        return id;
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

    // Overriding equals and hashCode to ensure products are compared by their unique ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }
}

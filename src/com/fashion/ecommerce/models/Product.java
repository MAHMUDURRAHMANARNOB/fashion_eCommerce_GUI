package com.fashion.ecommerce.models;

public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private String size;
    private String imagePath;
    private int stock;

    public Product(int id, String name, String category, double price, String size, String imagePath, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.size = size;
        this.imagePath = imagePath;
        this.stock = stock;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getSize() { return size; }
    public String getImagePath() { return imagePath; }
    public int getStock() { return stock; }

    @Override
    public String toString() {
        return name + " - $" + price + " (" + size + ")";
    }
}
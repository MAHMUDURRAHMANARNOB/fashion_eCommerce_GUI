package com.fashion.ecommerce.models;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> items = new ArrayList<>();
    private double totalAmount;

    public void addItem(Product p) {
        items.add(p);
        totalAmount += p.getPrice();
    }

    public List<Product> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
}
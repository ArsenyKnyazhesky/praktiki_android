package com.example.listsapp;

public class Product {
    private final String name;
    private final String unit;
    private int count;

    public Product(String name, int count, String unit) {
        this.name = name;
        this.count = count;
        this.unit = unit;
    }

    public String getName() { return name; }
    public String getUnit() { return unit; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
}

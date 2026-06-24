package com.example.product_management.model;

public class Product {
    private Long id;
    private String name;
    private double price;

    // Constructor không tham số (Bắt buộc trong Java Beans)
    public Product() {
    }

    // Constructor đầy đủ tham số để khởi tạo nhanh dữ liệu giả lập
    public Product(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter và Setter cho các thuộc tính
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
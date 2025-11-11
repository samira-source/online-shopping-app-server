package com.onlineshopping.model;

import jakarta.persistence.*;

@Entity
@Table(name = "product") // maps to table "product"
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // maps to column "id"
    private Long id;

    @Column(name = "name") // maps to column "name"
    private String name;

    @Column(name = "price") // maps to column "price"
    private double price;

    @Column(name = "total_items") // maps to column "total_items"
    private int totalItems;

    @ManyToOne
    @JoinColumn(name = "category_id") // maps to column "category_id"
    private Category category;

    public Product() {}

    public Product(Long id, String name, Category category, double price, int totalItems) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.totalItems = totalItems;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getTotalItems() { return totalItems; }
    public void setTotalItems(int totalItems) { this.totalItems = totalItems; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}



package com.ercanbeyen.inventorymanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String category;
    private String supplier;
    private Double rating;
    private Double price;
    private Integer stock;

    public Product(String name, String category, String supplier, Double rating, Double price, Integer stock) {
        this.name = name;
        this.category = category;
        this.supplier = supplier;
        this.rating = rating;
        this.price = price;
        this.stock = stock;
    }
}

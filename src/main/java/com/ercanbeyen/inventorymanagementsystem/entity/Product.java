package com.ercanbeyen.inventorymanagementsystem.entity;

import jakarta.persistence.*;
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
    @Column(length = 50, unique = true, nullable = false)
    private String name;
    @Column(length = 50, nullable = false)
    private String category;
    @Column(length = 50, nullable = false)
    private String supplier;
    @Column(nullable = false)
    private Double rating;
    @Column(nullable = false)
    private Double price;
    @Column(nullable = false)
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

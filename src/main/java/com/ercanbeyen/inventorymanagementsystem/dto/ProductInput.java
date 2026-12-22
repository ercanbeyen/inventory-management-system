package com.ercanbeyen.inventorymanagementsystem.dto;

public record ProductInput(String name, String category, String supplier, Double rating, Double price, Integer stock) {

}

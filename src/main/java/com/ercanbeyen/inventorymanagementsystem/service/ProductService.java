package com.ercanbeyen.inventorymanagementsystem.service;

import com.ercanbeyen.inventorymanagementsystem.dto.ProductInput;
import com.ercanbeyen.inventorymanagementsystem.entity.Product;

import java.util.List;

public interface ProductService {
    Product createProduct(ProductInput input);
    Product updateProduct(Integer id, ProductInput input);
    List<Product> getProducts();
    Product getProduct(Integer id);
    void deleteProduct(Integer id);
}

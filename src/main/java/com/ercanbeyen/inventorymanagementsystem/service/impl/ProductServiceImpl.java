package com.ercanbeyen.inventorymanagementsystem.service.impl;

import com.ercanbeyen.inventorymanagementsystem.dto.ProductInput;
import com.ercanbeyen.inventorymanagementsystem.entity.Product;
import com.ercanbeyen.inventorymanagementsystem.exception.EntityNotFoundException;
import com.ercanbeyen.inventorymanagementsystem.repository.ProductRepository;
import com.ercanbeyen.inventorymanagementsystem.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Product createProduct(ProductInput input) {
        Product product = new Product(input.name(), input.category(), input.supplier(), input.rating(), input.price(), input.stock());
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Integer id, ProductInput input) {
        Product product = findById(id);

        product.setName(input.name());
        product.setCategory(input.category());
        product.setSupplier(input.supplier());
        product.setRating(input.rating());
        product.setPrice(input.price());
        product.setStock(input.stock());

        return productRepository.save(product);
    }

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProduct(Integer id) {
        return findById(id);
    }

    @Override
    public void deleteProduct(Integer id) {
        productRepository.delete(findById(id));
    }

    private Product findById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }
}

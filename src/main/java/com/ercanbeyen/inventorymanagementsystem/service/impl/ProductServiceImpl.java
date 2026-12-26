package com.ercanbeyen.inventorymanagementsystem.service.impl;

import com.ercanbeyen.inventorymanagementsystem.dto.ProductInput;
import com.ercanbeyen.inventorymanagementsystem.entity.Product;
import com.ercanbeyen.inventorymanagementsystem.exception.EntityExistsException;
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
        if (productRepository.existsByName(input.name())) {
            throw new EntityExistsException("Product with name " + input.name() + " already exists");
        }

        Product newProduct = new Product(input.name(), input.category(), input.supplier(), input.rating(), input.price(), input.stock());

        return productRepository.save(newProduct);
    }

    @Override
    public Product updateProduct(Integer id, ProductInput input) {
        Product existingProduct = findById(id);

        if (!existingProduct.getName().equals(input.name()) && productRepository.existsByName(input.name())) {
            throw new EntityExistsException("Product with name " + input.name() + " already exists");
        }

        existingProduct.setName(input.name());
        existingProduct.setCategory(input.category());
        existingProduct.setSupplier(input.supplier());
        existingProduct.setRating(input.rating());
        existingProduct.setPrice(input.price());
        existingProduct.setStock(input.stock());

        return productRepository.save(existingProduct);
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

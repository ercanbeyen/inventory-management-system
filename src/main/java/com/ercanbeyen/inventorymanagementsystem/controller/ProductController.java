package com.ercanbeyen.inventorymanagementsystem.controller;

import com.ercanbeyen.inventorymanagementsystem.dto.ProductInput;
import com.ercanbeyen.inventorymanagementsystem.entity.Product;
import com.ercanbeyen.inventorymanagementsystem.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @MutationMapping
    public Product createProduct(@Argument @Valid ProductInput input) {
        return productService.createProduct(input);
    }

    @MutationMapping
    public Product updateProduct(@Argument Integer id, @Argument @Valid ProductInput input) {
        return productService.updateProduct(id, input);
    }

    @QueryMapping
    public List<Product> getProducts() {
        return productService.getProducts();
    }

    @QueryMapping
    public Product getProduct(@Argument Integer id) {
        return productService.getProduct(id);
    }

    @MutationMapping
    public String deleteProduct(@Argument Integer id) {
        productService.deleteProduct(id);
        return "Product has been deleted";
    }
}

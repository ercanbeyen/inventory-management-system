package com.ercanbeyen.inventorymanagementsystem.service;

import com.ercanbeyen.inventorymanagementsystem.dto.ProductInput;
import com.ercanbeyen.inventorymanagementsystem.entity.Product;
import com.ercanbeyen.inventorymanagementsystem.repository.ProductRepository;
import com.ercanbeyen.inventorymanagementsystem.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void createProduct_shouldSaveProduct() {
        ProductInput expected = new ProductInput("First", "Electronics", "GSL", 4.5, 30D, 90);
        Product productToSave = new Product(expected.name(), expected.category(), expected.supplier(), expected.rating(), expected.price(), expected.stock());
        Product savedProduct = new Product(1, productToSave.getName(), productToSave.getCategory(), productToSave.getSupplier(), productToSave.getRating(), productToSave.getPrice(), productToSave.getStock());

        Mockito.when(productRepository.save(ArgumentMatchers.any())).thenReturn(savedProduct);

        Product actual = productService.createProduct(expected);

        ArgumentCaptor<Product> productArgumentCaptor = ArgumentCaptor.forClass(Product.class);
        Mockito.verify(productRepository).save(productArgumentCaptor.capture());

        Product capturedProduct = productArgumentCaptor.getValue();

        Assertions.assertEquals(productToSave.getName(), capturedProduct.getName());
        Assertions.assertEquals(expected.price(), actual.getPrice());
    }

    @Test
    void updateProduct_shouldSaveProduct() {
        Product existingProduct = new Product(1, "First", "Electronics", "GSL", 4.5, 30D, 90);
        ProductInput expected = new ProductInput("Updated First", existingProduct.getCategory(), existingProduct.getSupplier(), existingProduct.getRating(), existingProduct.getPrice(), existingProduct.getStock());
        Product productToUpdate = new Product(existingProduct.getId(), expected.name(), expected.category(), expected.supplier(), expected.rating(), expected.price(), expected.stock());
        Product savedProduct = new Product(productToUpdate.getId(), productToUpdate.getName(), productToUpdate.getCategory(), productToUpdate.getSupplier(), productToUpdate.getRating(), productToUpdate.getPrice(), productToUpdate.getStock());

        Mockito.when(productRepository.findById(ArgumentMatchers.anyInt())).thenReturn(Optional.of(existingProduct));
        Mockito.when(productRepository.save(ArgumentMatchers.any())).thenReturn(savedProduct);

        Product actual = productService.updateProduct(productToUpdate.getId(), expected);

        ArgumentCaptor<Product> productArgumentCaptor = ArgumentCaptor.forClass(Product.class);
        Mockito.verify(productRepository).save(productArgumentCaptor.capture());

        Product capturedProduct = productArgumentCaptor.getValue();

        Assertions.assertEquals(productToUpdate.getName(), capturedProduct.getName());
        Assertions.assertEquals(expected.price(), actual.getPrice());
    }

    @Test
    void getProduct_shouldReturnProduct() {
        Product expected = new Product(1, "First", "Electronics", "GSL", 4.5, 30D, 90);

        Mockito.when(productRepository.findById(ArgumentMatchers.anyInt())).thenReturn(Optional.of(expected));

        Product actual = productService.getProduct(1);

        Mockito.verify(productRepository).findById(ArgumentMatchers.anyInt());

        Assertions.assertEquals(expected.getStock(), actual.getStock());
    }

    @Test
    void getProducts_shouldReturnProducts() {
        List<Product> expected = List.of(new Product(1, "First", "Electronics", "GSL", 4.5, 30D, 90));

        Mockito.when(productRepository.findAll()).thenReturn(expected);
        List<Product> actual = productService.getProducts();

        Mockito.verify(productRepository).findAll();

        Assertions.assertEquals(expected.size(), actual.size());
    }

    @Test
    void deleteProduct_shouldRemoveProduct() {
        Product existingProduct = new Product(1, "First", "Electronics", "GSL", 4.5, 30D, 90);

        Mockito.when(productRepository.findById(ArgumentMatchers.anyInt())).thenReturn(Optional.of(existingProduct));
        Mockito.doNothing().when(productRepository).delete(ArgumentMatchers.any());

        productService.deleteProduct(existingProduct.getId());

        ArgumentCaptor<Product> productArgumentCaptor = ArgumentCaptor.forClass(Product.class);
        Mockito.verify(productRepository).delete(productArgumentCaptor.capture());
    }
}

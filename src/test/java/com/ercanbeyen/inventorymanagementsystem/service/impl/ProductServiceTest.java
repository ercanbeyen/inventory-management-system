package com.ercanbeyen.inventorymanagementsystem.service.impl;

import com.ercanbeyen.inventorymanagementsystem.dto.ProductInput;
import com.ercanbeyen.inventorymanagementsystem.entity.Product;
import com.ercanbeyen.inventorymanagementsystem.exception.EntityExistsException;
import com.ercanbeyen.inventorymanagementsystem.exception.EntityNotFoundException;
import com.ercanbeyen.inventorymanagementsystem.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @Captor
    private ArgumentCaptor<Product> productArgumentCaptor;
    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void createProduct_shouldSaveProduct() {
        ProductInput expected = new ProductInput("First", "Electronics", "GSL", 4.5, 30D, 90);
        Product savedProduct = new Product(1, expected.name(), expected.category(), expected.supplier(), expected.rating(), expected.price(), expected.stock());

        when(productRepository.save(any())).thenReturn(savedProduct);

        Product actual = productService.createProduct(expected);

        verify(productRepository).save(productArgumentCaptor.capture());

        Product capturedProduct = productArgumentCaptor.getValue();

        assertEquals(expected.name(), capturedProduct.getName());
        assertEquals(expected.price(), actual.getPrice());
    }

    @Test
    void createProduct_shouldThrowEntityExistsException() {
        ProductInput input = new ProductInput("First", "Electronics", "GSL", 4.5, 30D, 90);

        when(productRepository.existsByName(any())).thenReturn(true);

        assertThrows(EntityExistsException.class, () -> productService.createProduct(input));

        verify(productRepository).existsByName(anyString());
        verify(productRepository, never()).save(any());
        verifyNoMoreInteractions(productRepository);
    }

    @Test
    void updateProduct_shouldSaveProduct() {
        int existingId = 1;
        Product existingProduct = new Product(existingId, "First", "Electronics", "GSL", 4.5, 30D, 90);
        ProductInput expected = new ProductInput("Updated First", existingProduct.getCategory(), existingProduct.getSupplier(), existingProduct.getRating(), existingProduct.getPrice(), existingProduct.getStock());
        Product savedProduct = new Product(existingId, expected.name(), expected.category(), expected.supplier(), expected.rating(), expected.price(), expected.stock());

        when(productRepository.findById(anyInt())).thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any())).thenReturn(savedProduct);

        Product actual = productService.updateProduct(existingId, expected);

        verify(productRepository).save(productArgumentCaptor.capture());

        Product capturedProduct = productArgumentCaptor.getValue();

        assertEquals(existingProduct.getName(), capturedProduct.getName());
        assertEquals(expected.price(), actual.getPrice());
    }

    @Test
    void updateProduct_shouldThrowEntityExistsException() {
        int existingId = 2;
        Product existingProduct = new Product(existingId, "Second", "Electronics", "GSL", 4.5, 30D, 90);
        ProductInput input = new ProductInput("Updated First", "Electronics", "GSL", 4.5, 30D, 90);

        when(productRepository.findById(anyInt())).thenReturn(Optional.of(existingProduct));
        when(productRepository.existsByName(any())).thenReturn(true);

        assertThrows(EntityExistsException.class, () -> productService.updateProduct(existingId, input));

        verify(productRepository).existsByName(anyString());
        verify(productRepository, never()).save(any());
        verifyNoMoreInteractions(productRepository);
    }

    @Test
    void getProduct_shouldReturnProduct() {
        int existingId = 1;
        Product expected = new Product(existingId, "First", "Electronics", "GSL", 4.5, 30D, 90);

        when(productRepository.findById(anyInt())).thenReturn(Optional.of(expected));

        Product actual = productService.getProduct(existingId);

        verify(productRepository).findById(anyInt());

        assertEquals(expected.getStock(), actual.getStock());
    }

    @Test
    void getProduct_shouldThrowEntityNotFoundException() {
        int missingId = 20;

        when(productRepository.findById(anyInt())).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> productService.getProduct(missingId));

        verify(productRepository).findById(anyInt());
    }

    @Test
    void getProducts_shouldReturnProducts() {
        List<Product> expected = List.of(new Product(1, "First", "Electronics", "GSL", 4.5, 30D, 90));

        when(productRepository.findAll()).thenReturn(expected);

        List<Product> actual = productService.getProducts();

        verify(productRepository).findAll();

        assertEquals(expected.size(), actual.size());
    }

    @Test
    void deleteProduct_shouldRemoveProduct() {
        Product existingProduct = new Product(1, "First", "Electronics", "GSL", 4.5, 30D, 90);

        when(productRepository.findById(anyInt())).thenReturn(Optional.of(existingProduct));
        doNothing().when(productRepository).delete(any());

        assertDoesNotThrow(() -> productService.deleteProduct(existingProduct.getId()));

        verify(productRepository).delete(productArgumentCaptor.capture());
    }

    @Test
    void deleteProduct_shouldThrowEntityNotFoundException() {
        int missingId = 20;

        when(productRepository.findById(anyInt())).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> productService.getProduct(missingId));

        verify(productRepository).findById(anyInt());
        verify(productRepository, never()).delete(any());
        verifyNoMoreInteractions(productRepository);
    }
}

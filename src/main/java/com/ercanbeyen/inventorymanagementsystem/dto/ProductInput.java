package com.ercanbeyen.inventorymanagementsystem.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Range;

public record ProductInput(
        @NotBlank(message = "Name is mandatory")
        String name,
        @NotBlank(message = "Category is mandatory")
        String category,
        @NotBlank(message = "Supplier is mandatory")
        String supplier,
        @Range(min = 1, max = 5, message = "Rating must be between {min} and {max}")
        @NotNull(message = "Rating is mandatory")
        Double rating,
        @Min(value = 0, message = "Price should be at least {value}")
        @NotNull(message = "Price is mandatory")
        Double price,
        @Min(value = 0, message = "Stock should be at least {value}")
        @NotNull(message = "Stock is mandatory")
        Integer stock) {

}

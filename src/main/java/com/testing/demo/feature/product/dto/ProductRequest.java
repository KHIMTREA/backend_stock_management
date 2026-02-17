package com.testing.demo.feature.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank
        String productName,

        @NotNull(message = "CategoryId is required")
        Long categoryId,

        @NotBlank
        String unit,

        @NotNull
        BigDecimal costPrice,

        @NotNull
        BigDecimal sellingPrice,

        Integer reorderLevel,

        @NotNull
        Boolean status
) {
}

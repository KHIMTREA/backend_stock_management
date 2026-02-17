package com.testing.demo.feature.sale_Details.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record SaleDetailsRequest(
        @NotNull(message = "Sale ID is required")
        Long saleId,

        @NotNull(message = "Product ID is required")
        Long productId,

        @NotNull(message = "Quantity is required")
        @Min(value = 1, message = "Quantity must be at least 1")
        Integer qty,

        @NotNull(message = "Price is required")
        BigDecimal price
) {
}

package com.testing.demo.feature.sale.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record SaleRequest(
        @NotNull
        Long customerId,

        @NotNull(message = "Status is required")

        boolean status,
        @NotNull(message = "Total amount is required")
        @Positive(message = "Total amount must be greater than zero")
        BigDecimal totalAmount
) {
}

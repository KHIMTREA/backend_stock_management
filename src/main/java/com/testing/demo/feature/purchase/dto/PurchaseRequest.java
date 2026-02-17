package com.testing.demo.feature.purchase.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PurchaseRequest(
        @NotNull(message = "Supplier ID is required")
        Long supplierId,



        @NotNull(message = "Status is required")
        Boolean status,

        @NotNull(message = "Total amount is required")
        @DecimalMin(value = "0.01", message = "Total amount must be greater than 0")
        @Digits(integer = 13, fraction = 2, message = "Invalid amount format")
        BigDecimal totalAmount
) {
}

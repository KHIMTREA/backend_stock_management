package com.testing.demo.feature.purchase_detail.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PurchaseDetailRequest(
        @NotNull Long purchaseId,
        @NotNull Long productId,
        @Min(1) Integer qty,
        @Positive BigDecimal price,

        @NotNull(message = "Total amount is required")
        @DecimalMin(value = "0.01", message = "Total amount must be greater than 0")
        @Digits(integer = 13, fraction = 2, message = "Invalid amount format")
                BigDecimal totalAmount
) {
}

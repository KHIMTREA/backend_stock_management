package com.testing.demo.feature.purchase_detail.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PurchaseDetailRequest(
        @NotNull Long purchaseId,
        @NotNull Long productId,
        @Min(1) Integer qty,
        @Positive BigDecimal price
) {
}

package com.testing.demo.feature.purchase.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PurchaseRequest(
        @NotNull(message = "Supplier ID is required")
        Long supplierId,



        @NotNull(message = "Status is required")
        boolean status


) {
}

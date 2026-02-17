package com.testing.demo.feature.sale.dto;

import com.testing.demo.domain.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleRequest(
        @NotNull
        Long customerId,

        @NotNull(message = "Status is required")

        Status status,
        @NotNull(message = "Total amount is required")
        @Positive(message = "Total amount must be greater than zero")
        BigDecimal totalAmount
) {
}

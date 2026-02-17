package com.testing.demo.feature.transaction.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionRequest(
        @NotBlank(message = "Transaction code is required")
        String transactionCode,

        // Foreign keys (use IDs instead of entities in DTO)
        @NotNull(message = "Customer ID is required")
        Long customerId,

        @NotNull(message = "Supplier ID is required")
        Long supplierId,

        @NotBlank(message = "Transaction type is required")
        String type,

        @NotNull(message = "Transaction date is required")
        LocalDateTime date,

        @DecimalMin(value = "0.0", inclusive = true, message = "Discount must be >= 0")
        @Digits(integer = 17, fraction = 2)
        BigDecimal discountAmount,

        @DecimalMin(value = "0.0", inclusive = true, message = "Tax must be >= 0")
        @Digits(integer = 17, fraction = 2)
        BigDecimal tax,

        @NotBlank(message = "Payment method is required")
        String paymentMethod,

        @NotNull(message = "Status is required")
        Boolean status,

        @NotNull(message = "Total amount is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Total amount must be > 0")
        @Digits(integer = 17, fraction = 2)
        BigDecimal totalAmount
) {
}

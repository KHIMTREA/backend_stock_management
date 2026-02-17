package com.testing.demo.feature.supplier.dto;

import com.testing.demo.domain.Status;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record SupplierRequest(
        @NotBlank(message = "Supplier name is required")
        @Size(max = 100, message = "Supplier name must not exceed 100 characters")
        String supplierName,

        @Size(max = 20, message = "Phone must not exceed 20 characters")
        String phone,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @Size(max = 100, message = "Email must not exceed 100 characters")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        String password,

        @NotBlank(message = "Address is required")
        String address,

        @NotNull(message = "Status is required")
        Boolean status
) {
}

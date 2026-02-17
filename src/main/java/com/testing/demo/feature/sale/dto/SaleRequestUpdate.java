package com.testing.demo.feature.sale.dto;

import com.testing.demo.domain.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record SaleRequestUpdate(String customerName,   // optional but useful in response
                                LocalDateTime orderDate,
                                Status status,
                                BigDecimal totalAmount) {
}

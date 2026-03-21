package com.testing.demo.feature.sale.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record SaleRequestUpdate(String customerName,   // optional but useful in response
                                LocalDateTime orderDate,
                                boolean status,
                                BigDecimal totalAmount) {
}

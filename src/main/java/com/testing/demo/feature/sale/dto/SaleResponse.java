package com.testing.demo.feature.sale.dto;


import com.testing.demo.domain.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleResponse(
        String uuid,
        Long customerId,
        String customerName,   // optional but useful in response
        LocalDateTime orderDate,
        Status status,
        BigDecimal totalAmount
) {

}

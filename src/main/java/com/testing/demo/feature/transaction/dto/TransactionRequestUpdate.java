package com.testing.demo.feature.transaction.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record TransactionRequestUpdate(

        String transactionCode,
        Long customerId,


        Long supplierId,


        String type,


        LocalDateTime date,


        BigDecimal discountAmount,


        BigDecimal tax,

        String paymentMethod,

        Boolean status,


        BigDecimal totalAmount,
        LocalDateTime updatedAt
) {
}

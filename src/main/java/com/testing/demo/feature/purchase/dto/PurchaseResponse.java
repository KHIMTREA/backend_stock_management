package com.testing.demo.feature.purchase.dto;




import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PurchaseResponse(
       Long id,
        String uuid,
        Long supplierId,





       LocalDateTime orderDate,
       LocalDateTime createdAt,

        BigDecimal totalAmount,
       Boolean status
) {

}

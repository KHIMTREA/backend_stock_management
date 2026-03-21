package com.testing.demo.feature.purchase_detail.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PurchaseDetailResponse(
        Long id,
        String uuid,
        Long purchaseId,
        Long productId,
        Integer qty,
        BigDecimal price
        ,


        BigDecimal totalAmount
) {

}

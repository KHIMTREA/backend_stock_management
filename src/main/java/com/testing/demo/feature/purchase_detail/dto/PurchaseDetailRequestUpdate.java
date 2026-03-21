package com.testing.demo.feature.purchase_detail.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;


public record PurchaseDetailRequestUpdate(

        Long purchaseId,
        Long productId,
        Integer qty,
        BigDecimal price
        ,


        BigDecimal totalAmount
) {
}

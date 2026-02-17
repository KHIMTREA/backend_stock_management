package com.testing.demo.feature.purchase.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;


public record PurchaseRequestUpdate(

        Long supplierId,


        Boolean status,


        BigDecimal totalAmount
) {
}

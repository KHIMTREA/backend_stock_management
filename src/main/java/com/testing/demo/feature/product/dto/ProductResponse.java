package com.testing.demo.feature.product.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductResponse(
        String uuid,
        String productName,

        Long categoryId ,

        String unit,
        BigDecimal costPrice,
        BigDecimal sellingPrice,
        Integer reorderLevel,
        Boolean status
) {

}

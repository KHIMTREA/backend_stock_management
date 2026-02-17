package com.testing.demo.feature.sale_Details.dto;


import java.math.BigDecimal;

public record SaleDetailsResponse(
        Long id,
        String uuid,

        Long saleId,
        Long productId,

        String productName,

        int qty,
        BigDecimal price

) {

}

package com.testing.demo.feature.sale_Details.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;


public record SaleDetailsRequestUpdate(
        @NotNull Long saleId,
        @NotNull Long productId,

                                @NotNull
                                @Min(1)
                                Integer qty,

                                @NotNull
                                BigDecimal price) {
}

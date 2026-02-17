package com.testing.demo.feature.stock.dto;

import com.testing.demo.domain.MovementType;

public record StockRequestUpdate(
        Long productId,            // store FK as ID
        MovementType movementType,
        Integer qty,
        String reference
) {
}

package com.testing.demo.feature.stock.dto;

import com.testing.demo.domain.MovementType;

import java.time.LocalDateTime;

public record StockResponse(
        String uuid,
        Long productId,            // store FK as ID
        MovementType movementType,
        Integer qty,
        String reference,
        LocalDateTime createdAt
) {
}

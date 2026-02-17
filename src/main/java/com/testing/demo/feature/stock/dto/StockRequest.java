package com.testing.demo.feature.stock.dto;

import com.testing.demo.domain.MovementType;

import com.testing.demo.domain.Referance;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record StockRequest(@NotNull Long productId, @NotNull// store FK as ID
MovementType movementType, @NotNull Integer qty, @NotNull Referance reference) {
}

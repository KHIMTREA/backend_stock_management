package com.testing.demo.feature.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CategoryRequest(
        @NotBlank
        @NotNull
        String categoryName,
//        @NotBlank
//        String type,
        String description
) {
}

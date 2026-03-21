package com.testing.demo.feature.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CategoryResponse(
        Long id,
        String uuid,
        String categoryName,
//        String type,
        String description
) {

}

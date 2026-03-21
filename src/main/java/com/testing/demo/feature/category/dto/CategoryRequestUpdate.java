package com.testing.demo.feature.category.dto;

import jakarta.validation.constraints.NotBlank;


public record CategoryRequestUpdate(

                                    String categoryName,
//                                    String type,
                                    String description) {
}

package com.testing.demo.feature.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CustomerResponse(
        String uuid,

        String name,


        String email,


        String phone,
        String address
) {
}

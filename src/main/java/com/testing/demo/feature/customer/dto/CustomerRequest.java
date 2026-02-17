package com.testing.demo.feature.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 100)
        String name,

        @Email(message = "Email must be valid")
        @Size(max = 100)
        String email,

        @Size(max = 20)
        String phone,

        @NotBlank(message = "Address is required")
        String address
) {
}

package com.testing.demo.feature.supplier.dto;

import com.testing.demo.domain.Status;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record SupplierRequestUpdate(@NotBlank(message = "Supplier name is required")

                                    String supplierName,


                                    String phone,


                                    String email,


                                    String password,


                                    String address,


                                    Boolean status) {
}

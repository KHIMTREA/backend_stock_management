package com.testing.demo.feature.supplier.dto;

import jakarta.validation.constraints.NotBlank;


public record SupplierRequestUpdate(@NotBlank(message = "Supplier name is required")

                                    String supplierName,


                                    String phone,


                                    String email,


                                    String password,


                                    String address,


                                    Boolean status) {
}

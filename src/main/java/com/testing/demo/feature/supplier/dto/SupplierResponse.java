package com.testing.demo.feature.supplier.dto;


public record SupplierResponse(
        Long id,
        String uuid,
        String supplierName,

        String phone,


        String email,


        String password,


        String address,

        Boolean status
) {

}

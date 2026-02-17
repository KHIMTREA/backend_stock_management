package com.testing.demo.mapper;


import com.testing.demo.domain.Customer;
import com.testing.demo.domain.Supplier;
import com.testing.demo.feature.customer.dto.CustomerRequest;
import com.testing.demo.feature.customer.dto.CustomerRequestUpdate;
import com.testing.demo.feature.customer.dto.CustomerResponse;
import com.testing.demo.feature.supplier.dto.SupplierRequest;
import com.testing.demo.feature.supplier.dto.SupplierRequestUpdate;
import com.testing.demo.feature.supplier.dto.SupplierResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface SupplierMapper {
    Supplier fromSupplierRequest(SupplierRequest supplierRequest);
    SupplierResponse toSupplierResponse(Supplier supplier);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateSupplierRequest(@MappingTarget Supplier supplier, SupplierRequestUpdate supplierRequestUpdate);
}

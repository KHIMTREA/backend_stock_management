package com.testing.demo.mapper;


import com.testing.demo.domain.Customer;
import com.testing.demo.domain.Stock;
import com.testing.demo.feature.customer.dto.CustomerRequest;
import com.testing.demo.feature.customer.dto.CustomerRequestUpdate;
import com.testing.demo.feature.customer.dto.CustomerResponse;
import com.testing.demo.feature.stock.dto.StockRequest;
import com.testing.demo.feature.stock.dto.StockRequestUpdate;
import com.testing.demo.feature.stock.dto.StockResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface CustomerMapper {
    Customer fromCustomerRequest(CustomerRequest customerRequest);
    CustomerResponse toCustomerResponse(Customer customer);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateCustomerRequest(@MappingTarget Customer customer, CustomerRequestUpdate customerRequestUpdate);
}

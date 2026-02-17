package com.testing.demo.feature.customer;


import com.testing.demo.feature.customer.dto.CustomerRequest;
import com.testing.demo.feature.customer.dto.CustomerRequestUpdate;
import com.testing.demo.feature.customer.dto.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public interface CustomerService {

    void createCustomer(CustomerRequest customerRequest);
    Page<CustomerResponse> getAllCustomers(int pageNumber, int pageSize);
    CustomerResponse getCustomerByUuid(String uuid);
    CustomerResponse updateByCustomerUuid(String uuid, CustomerRequestUpdate customerRequestUpdate);
    void deleteByCustomerUuid (String uuid);
}

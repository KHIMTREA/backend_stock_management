package com.testing.demo.feature.customer;

import com.testing.demo.domain.Customer;
import com.testing.demo.feature.customer.dto.CustomerRequest;
import com.testing.demo.feature.customer.dto.CustomerRequestUpdate;
import com.testing.demo.feature.customer.dto.CustomerResponse;
import com.testing.demo.mapper.CustomerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    @Override
    public void createCustomer(CustomerRequest customerRequest) {
        Customer customer=customerMapper.fromCustomerRequest(customerRequest);
        customer.setUuid(UUID.randomUUID().toString());
        customerRepository.save(customer);

    }

    @Override
    public Page<CustomerResponse> getAllCustomers(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Customer> customerPage=customerRepository.findAll(pageRequest);
        return customerPage.map(customerMapper::toCustomerResponse);
    }

    @Override
    public CustomerResponse getCustomerByUuid(String uuid) {
        Customer customer=customerRepository.findByUuid(uuid).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Customer %s not found",uuid))
        );
        return customerMapper.toCustomerResponse(customer);
    }

    @Override
    public CustomerResponse updateByCustomerUuid(String uuid, CustomerRequestUpdate customerRequestUpdate) {
        Customer customer=customerRepository.findByUuid(uuid).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Customer %s not found",uuid))
        );
        customerMapper.updateCustomerRequest(customer,customerRequestUpdate);
        customerRepository.save(customer);
    return customerMapper.toCustomerResponse(customer);
    }

    @Override
    public void deleteByCustomerUuid(String uuid) {
        Customer customer=customerRepository.findByUuid(uuid).orElseThrow(
                ()-> new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Customer %s not found",uuid))
        );
        customerRepository.delete(customer);
    }
}

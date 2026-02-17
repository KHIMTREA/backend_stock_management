package com.testing.demo.feature.customer;

import com.testing.demo.feature.customer.dto.CustomerRequest;
import com.testing.demo.feature.customer.dto.CustomerRequestUpdate;
import com.testing.demo.feature.customer.dto.CustomerResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customer")
public class CustomerController {
    private final CustomerService customerService;
    @PostMapping()
    public void createCustomer(@Valid @RequestBody CustomerRequest customerRequest) {
        customerService.createCustomer(customerRequest);
    }

    @GetMapping
    public Page<CustomerResponse> getAllCustomers(@RequestParam(defaultValue = "0") int pageNumber,
                                                  @RequestParam(defaultValue = "25") int pageSize) {
        return customerService.getAllCustomers(pageNumber,pageSize);
    }

    @GetMapping("/{uuid}")
    public CustomerResponse getCustomerByUuid(@PathVariable String uuid) {
        return customerService.getCustomerByUuid(uuid);
    }

    @PatchMapping("/{uuid}")
    public CustomerResponse updateByCustomerUuid(@PathVariable String uuid,@RequestBody CustomerRequestUpdate customerRequestUpdate) {
        return customerService.updateByCustomerUuid(uuid,customerRequestUpdate);
    }

    @DeleteMapping("/{uuid}")
    public void deleteByCustomerUuid(@PathVariable String uuid) {
customerService.deleteByCustomerUuid(uuid);
    }
}

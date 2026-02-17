package com.testing.demo.feature.customer;

import com.testing.demo.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    Optional<Customer> findByUuid(String uuid);
    Optional<Customer> findById(Long id);
}

package com.testing.demo.feature.payment;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

    Optional<Payment> findByUuid(String uuid);
    Optional<Payment> findById(Long id);
}

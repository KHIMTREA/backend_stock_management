package com.testing.demo.feature.transaction;



import com.testing.demo.domain.PurchaseDetail;
import com.testing.demo.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {

    Optional<Transaction> findByUuid(String uuid);
    Optional<Transaction> findById(Long id);
}

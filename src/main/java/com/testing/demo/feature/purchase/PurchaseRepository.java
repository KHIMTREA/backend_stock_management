package com.testing.demo.feature.purchase;



import com.testing.demo.domain.Product;
import com.testing.demo.domain.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PurchaseRepository extends JpaRepository<Purchase,Long> {

    Optional<Purchase> findByUuid(String uuid);
    Optional<Purchase> findById(Long id);
}

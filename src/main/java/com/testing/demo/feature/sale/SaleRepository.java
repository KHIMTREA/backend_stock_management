package com.testing.demo.feature.sale;



import com.testing.demo.domain.Product;
import com.testing.demo.domain.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SaleRepository extends JpaRepository<Sale,Long> {
    Optional<Sale> findByUuid(String uuid);
    Optional<Sale> findById(Long id);

}

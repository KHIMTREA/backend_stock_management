package com.testing.demo.feature.supplier;



import com.testing.demo.domain.Sale;
import com.testing.demo.domain.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SupplierRepository extends JpaRepository<Supplier,Long> {
    Optional<Supplier> findByUuid(String uuid);
    Optional<Supplier> findById(Long id);

}

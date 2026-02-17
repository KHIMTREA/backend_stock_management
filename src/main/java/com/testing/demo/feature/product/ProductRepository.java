package com.testing.demo.feature.product;



import com.testing.demo.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {

    Optional<Product> findByUuid(String uuid);
    Optional<Product> findById(Long id);
}

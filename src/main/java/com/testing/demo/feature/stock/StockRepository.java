package com.testing.demo.feature.stock;

import com.testing.demo.domain.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock,Long> {

    Optional<Stock> findByUuid(String uuid);
}

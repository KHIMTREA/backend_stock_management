package com.testing.demo.feature.sale_Details;



import com.testing.demo.domain.Sale;
import com.testing.demo.domain.SaleDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SaleDetailsRepository extends JpaRepository<SaleDetail,Long> {
    Optional<SaleDetail> findByUuid(String uuid);

}

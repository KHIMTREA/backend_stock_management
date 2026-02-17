package com.testing.demo.feature.purchase_detail;



import com.testing.demo.domain.Purchase;
import com.testing.demo.domain.PurchaseDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PurchaseDetailRepository extends JpaRepository<PurchaseDetail,Long> {

    Optional<PurchaseDetail> findByUuid(String uuid);
    Optional<PurchaseDetail> findById(Long id);
}

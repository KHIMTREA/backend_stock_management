package com.testing.demo.feature.purchase;


import com.testing.demo.feature.purchase.dto.PurchaseRequest;
import com.testing.demo.feature.purchase.dto.PurchaseRequestUpdate;
import com.testing.demo.feature.purchase.dto.PurchaseResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component

public interface PurchaseService {
    void createPurchase(PurchaseRequest purchaseRequest);
    Page<PurchaseResponse> getAllPurchases(int pageNumber, int pageSize);
    PurchaseResponse getPurchaseByUuid(String uuid);
    PurchaseResponse updateByPurchaseUuid(String uuid, PurchaseRequestUpdate purchaseRequestUpdate);
    void deleteByPurchaseUuid (String uuid);



}

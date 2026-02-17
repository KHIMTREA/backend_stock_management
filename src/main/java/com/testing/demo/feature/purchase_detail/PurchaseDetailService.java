package com.testing.demo.feature.purchase_detail;


import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequest;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequestUpdate;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component

public interface PurchaseDetailService {
    void createPurchaseDetail(PurchaseDetailRequest purchaseDetailRequest);
    Page<PurchaseDetailResponse> getAllPurchaseDetails(int pageNumber, int pageSize);
    PurchaseDetailResponse getPurchaseDetailByUuid(String uuid);
    PurchaseDetailResponse updateByPurchaseDetailUuid(String uuid, PurchaseDetailRequestUpdate purchaseDetailRequestUpdate);
    void deleteByPurchaseDetailUuid (String uuid);



}

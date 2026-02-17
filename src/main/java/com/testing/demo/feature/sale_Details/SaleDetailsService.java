package com.testing.demo.feature.sale_Details;


import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequest;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequestUpdate;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component

public interface SaleDetailsService {
    void createSaleDetail(SaleDetailsRequest saleDetailsRequest);
    Page<SaleDetailsResponse> getAllSaleDetails(int pageNumber, int pageSize);
    SaleDetailsResponse getSaleDetailByUuid(String uuid);
    SaleDetailsResponse updateBySaleDetailUuid(String uuid, SaleDetailsRequestUpdate saleDetailsRequestUpdate);
    void deleteBySaleDetailUuid (String uuid);



}

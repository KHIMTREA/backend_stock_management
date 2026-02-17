package com.testing.demo.feature.sale;


import com.testing.demo.feature.sale.dto.SaleRequest;
import com.testing.demo.feature.sale.dto.SaleRequestUpdate;
import com.testing.demo.feature.sale.dto.SaleResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component

public interface SaleService {
    void createSale(SaleRequest saleRequest);
    Page<SaleResponse> getAllSales(int pageNumber, int pageSize);
    SaleResponse getSaleByUuid(String uuid);
    SaleResponse updateBySaleUuid(String uuid, SaleRequestUpdate saleRequestUpdate);
    void deleteBySaleUuid (String uuid);



}

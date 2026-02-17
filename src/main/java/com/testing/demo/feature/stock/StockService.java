package com.testing.demo.feature.stock;

import com.testing.demo.feature.product.dto.ProductRequest;
import com.testing.demo.feature.product.dto.ProductRequestUpdate;
import com.testing.demo.feature.product.dto.ProductResponse;
import com.testing.demo.feature.stock.dto.StockRequest;
import com.testing.demo.feature.stock.dto.StockRequestUpdate;
import com.testing.demo.feature.stock.dto.StockResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public interface StockService {
    void createStock(StockRequest stockRequest);
    Page<StockResponse> getAllStocks(int pageNumber, int pageSize);
    StockResponse getStockByUuid(String uuid);
    StockResponse updateByStockUuid(String uuid, StockRequestUpdate stockRequestUpdate);
    void deleteByStockUuid (String uuid);
}

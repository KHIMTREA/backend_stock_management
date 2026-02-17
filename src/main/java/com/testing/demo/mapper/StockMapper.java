package com.testing.demo.mapper;


import com.testing.demo.domain.Stock;
import com.testing.demo.feature.product.dto.ProductRequest;
import com.testing.demo.feature.stock.dto.StockRequest;
import com.testing.demo.feature.stock.dto.StockRequestUpdate;
import com.testing.demo.feature.stock.dto.StockResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface StockMapper {
    Stock fromStockRequest(StockRequest stockRequest);
    StockResponse toStockResponse(Stock stock);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateStockRequest(@MappingTarget Stock stock, StockRequestUpdate stockRequestUpdate);
}

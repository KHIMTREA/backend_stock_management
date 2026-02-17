package com.testing.demo.mapper;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Sale;
import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import com.testing.demo.feature.sale.dto.SaleRequest;
import com.testing.demo.feature.sale.dto.SaleRequestUpdate;
import com.testing.demo.feature.sale.dto.SaleResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface SaleMapper {
    Sale fromSaleRequest(SaleRequest saleRequest);
    SaleResponse toSaleResponse(Sale sale);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateSaleRequest(@MappingTarget Sale sale, SaleRequestUpdate saleRequestUpdate);
}

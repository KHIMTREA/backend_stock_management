package com.testing.demo.mapper;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.SaleDetail;
import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import com.testing.demo.feature.sale.dto.SaleRequest;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequest;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequestUpdate;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface SaleDetailsMapper {
    SaleDetail fromSaleDetailRequest(SaleDetailsRequest saleDetailsRequest);
    SaleDetailsResponse toSaleDetailResponse(SaleDetail saleDetail);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateSaleDetailRequest(@MappingTarget SaleDetail saleDetail, SaleDetailsRequestUpdate saleDetailsRequestUpdate);
}

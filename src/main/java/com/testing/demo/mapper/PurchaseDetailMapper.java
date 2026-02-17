package com.testing.demo.mapper;


import com.testing.demo.domain.PurchaseDetail;
import com.testing.demo.domain.Sale;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequest;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequestUpdate;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailResponse;
import com.testing.demo.feature.sale.dto.SaleRequest;
import com.testing.demo.feature.sale.dto.SaleRequestUpdate;
import com.testing.demo.feature.sale.dto.SaleResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface PurchaseDetailMapper {
    PurchaseDetail fromPurchaseDetailRequest(PurchaseDetailRequest purchaseDetailRequest);
    PurchaseDetailResponse toPurchaseDetailResponse(PurchaseDetail purchaseDetail);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updatePurchaseDetailRequest(@MappingTarget PurchaseDetail purchaseDetail, PurchaseDetailRequestUpdate purchaseDetailRequestUpdate);
}

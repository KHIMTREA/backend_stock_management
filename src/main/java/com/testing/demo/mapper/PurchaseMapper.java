package com.testing.demo.mapper;


import com.testing.demo.domain.Product;
import com.testing.demo.domain.Purchase;
import com.testing.demo.feature.product.dto.ProductRequest;
import com.testing.demo.feature.product.dto.ProductRequestUpdate;
import com.testing.demo.feature.product.dto.ProductResponse;
import com.testing.demo.feature.purchase.dto.PurchaseRequest;
import com.testing.demo.feature.purchase.dto.PurchaseRequestUpdate;
import com.testing.demo.feature.purchase.dto.PurchaseResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface PurchaseMapper {
    Purchase fromPurchaseRequest(PurchaseRequest purchaseRequest);
    PurchaseResponse toPurchaseResponse(Purchase purchase);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updatePurchaseRequest(@MappingTarget Purchase purchase, PurchaseRequestUpdate purchaseRequestUpdate);
}

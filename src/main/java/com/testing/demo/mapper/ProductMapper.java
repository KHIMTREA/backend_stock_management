package com.testing.demo.mapper;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Product;
import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import com.testing.demo.feature.product.dto.ProductRequest;
import com.testing.demo.feature.product.dto.ProductRequestUpdate;
import com.testing.demo.feature.product.dto.ProductResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product fromProductRequest(ProductRequest productRequest);
    ProductResponse toProductResponse(Product product);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateProductRequest(@MappingTarget Product product, ProductRequestUpdate productRequestUpdate);
}

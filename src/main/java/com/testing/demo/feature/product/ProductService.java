package com.testing.demo.feature.product;


import com.testing.demo.feature.product.dto.ProductRequest;
import com.testing.demo.feature.product.dto.ProductRequestUpdate;
import com.testing.demo.feature.product.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component

public interface ProductService {
    void createProduct(ProductRequest productRequest);
    Page<ProductResponse> getAllProducts(int pageNumber, int pageSize);
    ProductResponse getProductByUuid(String uuid);
    ProductResponse updateByProductUuid(String uuid, ProductRequestUpdate productRequestUpdate);
    void deleteByProductUuid (String uuid);



}

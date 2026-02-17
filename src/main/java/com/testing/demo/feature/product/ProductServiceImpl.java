package com.testing.demo.feature.product;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Product;
import com.testing.demo.feature.category.CategoryRepository;
import com.testing.demo.feature.product.dto.ProductRequest;
import com.testing.demo.feature.product.dto.ProductRequestUpdate;
import com.testing.demo.feature.product.dto.ProductResponse;
import com.testing.demo.mapper.CategoryMapper;
import com.testing.demo.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductMapper productMapper;
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public void createProduct(ProductRequest productRequest) {
        Product product = productMapper.fromProductRequest(productRequest);
        Category category=categoryRepository.findById(productRequest.categoryId()).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("CategoryId = %s not found", productRequest.categoryId()))
        );

        String generateSku= category.getCategoryName()
                + "-" +
                product.getId();
        product.setUuid(UUID.randomUUID().toString());
        product.setCategory(category);
        product.setSku(generateSku);
        String barcode = UUID.randomUUID().toString().substring(0, 12).toUpperCase();
        product.setBarcode(barcode);
            LocalDateTime now = LocalDateTime.now();
            product.setCreatedAt(now);
        productRepository.save(product);
    }

    @Override
    public Page<ProductResponse> getAllProducts(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Product> productPage=productRepository.findAll(pageRequest);

        return productPage.map(productMapper::toProductResponse);
    }

    @Override
    public ProductResponse getProductByUuid(String uuid) {
        Product product=productRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Product = %s not found", uuid))
        );
        return productMapper.toProductResponse(product);
    }

    @Override
    public ProductResponse updateByProductUuid(String uuid, ProductRequestUpdate productRequestUpdate) {
        Product product=productRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Product = %s not found", uuid))
        );

        productMapper.updateProductRequest(product,productRequestUpdate);
        productRepository.save(product);
        return productMapper.toProductResponse(product);
    }

    @Override
    public void deleteByProductUuid(String uuid) {
        Product product=productRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Product = %s not found", uuid))
        );
        productRepository.delete(product);
    }
}

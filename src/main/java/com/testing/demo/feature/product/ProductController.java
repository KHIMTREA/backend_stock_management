package com.testing.demo.feature.product;


import com.testing.demo.feature.category.dto.CategoryResponse;
import com.testing.demo.feature.product.dto.ProductRequest;
import com.testing.demo.feature.product.dto.ProductRequestUpdate;
import com.testing.demo.feature.product.dto.ProductResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {
    private final ProductService productService;
    @PostMapping()
    public void createProduct(@Valid @RequestBody ProductRequest productRequest){
        productService.createProduct(productRequest);
    }

    @GetMapping()
    public Page<ProductResponse> getAllProducts(@RequestParam(defaultValue = "0") int pageNumber,
                                                  @RequestParam(defaultValue = "25") int pageSize){
        return productService.getAllProducts(pageNumber,pageSize);
    }


    @GetMapping("/{uuid}")
    public ProductResponse getProductByUuid(@PathVariable String uuid) {
        return productService.getProductByUuid(uuid);
    }

@PatchMapping("/{uuid}")
    public ProductResponse updateByProductUuid(@PathVariable String uuid, @Valid @RequestBody ProductRequestUpdate productRequestUpdate){
        return productService.updateByProductUuid(uuid,productRequestUpdate);
    }


    @DeleteMapping("/{uuid}")
    public void deleteByProductUuid(@PathVariable String uuid){
        productService.deleteByProductUuid(uuid);
    }


}

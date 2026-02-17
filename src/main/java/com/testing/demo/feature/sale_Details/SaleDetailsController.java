package com.testing.demo.feature.sale_Details;


import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequest;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequestUpdate;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sale_detail")
public class SaleDetailsController {
    private final SaleDetailsService saleDetailsService;

@PostMapping()
    public void createSaleDetail(@Valid @RequestBody SaleDetailsRequest saleDetailsRequest) {
    saleDetailsService.createSaleDetail(saleDetailsRequest);
    }
    @GetMapping()

    public Page<SaleDetailsResponse> getAllSaleDetails(@RequestParam(defaultValue = "0") int pageNumber,
                                                 @RequestParam(defaultValue = "25") int pageSize) {
        return saleDetailsService.getAllSaleDetails(pageNumber,pageSize);
    }

    @GetMapping("/{uuid}")
    public SaleDetailsResponse getSaleDetailByUuid(@PathVariable String uuid) {
        return saleDetailsService.getSaleDetailByUuid(uuid);
    }

    @PatchMapping("/{uuid}")
    public SaleDetailsResponse updateBySaleDetailUuid(@PathVariable String uuid, @Valid @RequestBody SaleDetailsRequestUpdate saleDetailsRequestUpdate) {
        return saleDetailsService.updateBySaleDetailUuid(uuid,saleDetailsRequestUpdate);
    }
    @DeleteMapping("/{uuid}")

    public void deleteBySaleDetailUuid(@PathVariable String uuid) {
saleDetailsService.deleteBySaleDetailUuid(uuid);
    }
}

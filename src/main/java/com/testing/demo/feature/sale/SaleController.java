package com.testing.demo.feature.sale;


import com.testing.demo.feature.sale.dto.SaleRequest;
import com.testing.demo.feature.sale.dto.SaleRequestUpdate;
import com.testing.demo.feature.sale.dto.SaleResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sale")
public class SaleController {
    private final SaleService saleService;

@PostMapping()
    public void createSale(@Valid @RequestBody SaleRequest saleRequest) {
        saleService.createSale(saleRequest);
    }
    @GetMapping()

    public Page<SaleResponse> getAllSales(@RequestParam(defaultValue = "0") int pageNumber,
                                          @RequestParam(defaultValue = "25") int pageSize) {
        return saleService.getAllSales(pageNumber,pageSize);
    }

    @GetMapping("/{uuid}")
    public SaleResponse getSaleByUuid(@PathVariable String uuid) {
        return saleService.getSaleByUuid(uuid);
    }

    @PatchMapping("/{uuid}")
    public SaleResponse updateBySaleUuid(@PathVariable String uuid,@Valid @RequestBody SaleRequestUpdate saleRequestUpdate) {
        return saleService.updateBySaleUuid(uuid,saleRequestUpdate);
    }
    @DeleteMapping("/{uuid}")

    public void deleteBySaleUuid(@PathVariable String uuid) {
saleService.deleteBySaleUuid(uuid);
    }
}

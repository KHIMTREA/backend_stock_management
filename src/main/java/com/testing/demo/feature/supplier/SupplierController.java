package com.testing.demo.feature.supplier;


import com.testing.demo.feature.supplier.dto.SupplierRequest;
import com.testing.demo.feature.supplier.dto.SupplierRequestUpdate;
import com.testing.demo.feature.supplier.dto.SupplierResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/supplier")
public class SupplierController {
    private final SupplierService supplierService;

@PostMapping()
    public void createSupplier(@Valid @RequestBody SupplierRequest supplierRequest) {
    supplierService.createSupplier(supplierRequest);
    }
    @GetMapping()

    public Page<SupplierResponse> getAllSuppliers(@RequestParam(defaultValue = "0") int pageNumber,
                                              @RequestParam(defaultValue = "25") int pageSize) {
        return supplierService.getAllSuppliers(pageNumber,pageSize);
    }

    @GetMapping("/{uuid}")
    public SupplierResponse getSupplierByUuid(@PathVariable String uuid) {
        return supplierService.getSupplierByUuid(uuid);
    }

    @PatchMapping("/{uuid}")
    public SupplierResponse updateBySupplierUuid(@PathVariable String uuid, @Valid @RequestBody SupplierRequestUpdate saleRequestUpdate) {
        return supplierService.updateBySupplierUuid(uuid,saleRequestUpdate);
    }
    @DeleteMapping("/{uuid}")

    public void deleteBySupplierUuid(@PathVariable String uuid) {
supplierService.deleteBySupplierUuid(uuid);
    }
}

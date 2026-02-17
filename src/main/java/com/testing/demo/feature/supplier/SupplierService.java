package com.testing.demo.feature.supplier;


import com.testing.demo.feature.supplier.dto.SupplierRequest;
import com.testing.demo.feature.supplier.dto.SupplierRequestUpdate;
import com.testing.demo.feature.supplier.dto.SupplierResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component

public interface SupplierService {
    void createSupplier(SupplierRequest supplierRequest);
    Page<SupplierResponse> getAllSuppliers(int pageNumber, int pageSize);
    SupplierResponse getSupplierByUuid(String uuid);
    SupplierResponse updateBySupplierUuid(String uuid, SupplierRequestUpdate supplierRequestUpdate);
    void deleteBySupplierUuid (String uuid);



}

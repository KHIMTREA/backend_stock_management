package com.testing.demo.feature.supplier;


import com.testing.demo.domain.Customer;
import com.testing.demo.domain.Product;
import com.testing.demo.domain.Sale;
import com.testing.demo.domain.Supplier;
import com.testing.demo.feature.customer.CustomerRepository;
import com.testing.demo.feature.supplier.dto.SupplierRequest;
import com.testing.demo.feature.supplier.dto.SupplierRequestUpdate;
import com.testing.demo.feature.supplier.dto.SupplierResponse;
import com.testing.demo.mapper.SaleMapper;
import com.testing.demo.mapper.SupplierMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;


    @Override
    public void createSupplier(SupplierRequest supplierRequest) {

       Supplier supplier= supplierMapper.fromSupplierRequest(supplierRequest);
       supplier.setUuid(UUID.randomUUID().toString());
       LocalDateTime now= LocalDateTime.now();
       supplier.setCreatedAt(now);
        supplierRepository.save(supplier);

    }

    @Override
    public Page<SupplierResponse> getAllSuppliers(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Supplier> supplierPage =supplierRepository.findAll(pageRequest);

        return supplierPage.map(supplierMapper::toSupplierResponse);
    }

    @Override
    public SupplierResponse getSupplierByUuid(String uuid) {
        Supplier supplier=supplierRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("uuid = %s not found", uuid))
        );


        return supplierMapper.toSupplierResponse(supplier);
    }

    @Override
    public SupplierResponse updateBySupplierUuid(String uuid, SupplierRequestUpdate supplierRequestUpdate) {
        Supplier supplier=supplierRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("uuid = %s not found", uuid))
        );
        supplierMapper.updateSupplierRequest(supplier,supplierRequestUpdate);
        supplierRepository.save(supplier);
        return supplierMapper.toSupplierResponse(supplier);
    }

    @Override
    public void deleteBySupplierUuid(String uuid) {
        Supplier supplier=supplierRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("uuid = %s not found", uuid))
        );
        supplierRepository.delete(supplier);
    }
}

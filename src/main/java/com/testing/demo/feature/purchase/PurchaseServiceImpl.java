package com.testing.demo.feature.purchase;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Product;
import com.testing.demo.domain.Purchase;
import com.testing.demo.domain.Supplier;
import com.testing.demo.feature.category.CategoryRepository;
import com.testing.demo.feature.purchase.dto.PurchaseRequest;
import com.testing.demo.feature.purchase.dto.PurchaseRequestUpdate;
import com.testing.demo.feature.purchase.dto.PurchaseResponse;
import com.testing.demo.feature.supplier.SupplierRepository;
import com.testing.demo.mapper.ProductMapper;
import com.testing.demo.mapper.PurchaseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PurchaseServiceImpl implements PurchaseService {

    private final SupplierRepository supplierRepository;
    private final PurchaseRepository purchaseRepository;
    private final PurchaseMapper purchaseMapper;


    @Override
    public void createPurchase(PurchaseRequest purchaseRequest) {
        Supplier supplier=supplierRepository.findById(purchaseRequest.supplierId()).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("supplierId = %s not found", purchaseRequest.supplierId()))
        );


        Purchase purchase=new Purchase();
        purchase.setUuid(UUID.randomUUID().toString());
        LocalDateTime now=LocalDateTime.now();
        purchase.setCreatedAt(now);
        purchase.setSupplier(supplier);
        purchase.setOrderDate(now);
                purchaseMapper.fromPurchaseRequest(purchaseRequest);

        purchaseRepository.save(purchase);

    }

    @Override
    public Page<PurchaseResponse> getAllPurchases(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Purchase> purchasePage=purchaseRepository.findAll(pageRequest);

        return purchasePage.map(purchaseMapper::toPurchaseResponse);

    }

    @Override
    public PurchaseResponse getPurchaseByUuid(String uuid) {
        Purchase purchase=purchaseRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Purchaseuuid = %s not found",uuid))
        );
        return purchaseMapper.toPurchaseResponse(purchase);
    }

    @Override
    public PurchaseResponse updateByPurchaseUuid(String uuid, PurchaseRequestUpdate purchaseRequestUpdate) {
        Purchase purchase=purchaseRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Purchaseuuid = %s not found",uuid))
        );
        purchaseMapper.updatePurchaseRequest(purchase,purchaseRequestUpdate);
        purchaseRepository.save(purchase);
        return purchaseMapper.toPurchaseResponse(purchase);
    }

    @Override
    public void deleteByPurchaseUuid(String uuid) {
        Purchase purchase=purchaseRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Purchaseuuid = %s not found",uuid))
        );
        purchaseRepository.delete(purchase);
    }
}

package com.testing.demo.feature.purchase_detail;


import com.testing.demo.domain.Product;
import com.testing.demo.domain.Purchase;
import com.testing.demo.domain.PurchaseDetail;
import com.testing.demo.domain.Supplier;
import com.testing.demo.feature.product.ProductRepository;
import com.testing.demo.feature.purchase.PurchaseRepository;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequest;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequestUpdate;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailResponse;
import com.testing.demo.feature.supplier.SupplierRepository;
import com.testing.demo.mapper.PurchaseDetailMapper;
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
public class PurchaseDetailServiceImpl implements PurchaseDetailService {

    private final PurchaseDetailMapper purchaseDetailMapper;
    private final PurchaseDetailRepository purchaseDetailRepository;
    private final PurchaseRepository purchaseRepository;
    private final ProductRepository productRepository;


    @Override
    public void createPurchaseDetail(PurchaseDetailRequest purchaseDetailRequest) {
        Product product = productRepository.findById(purchaseDetailRequest.productId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("productId = %s not found", purchaseDetailRequest.productId()))
        );
        Purchase purchase = purchaseRepository.findById(purchaseDetailRequest.purchaseId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("purchaseId = %s not found", purchaseDetailRequest.purchaseId()))
        );

        PurchaseDetail purchaseDetail=purchaseDetailMapper.fromPurchaseDetailRequest(purchaseDetailRequest);
        purchaseDetail.setUuid(UUID.randomUUID().toString());
        purchaseDetail.setProduct(product);
        purchaseDetail.setPurchase(purchase);
        purchaseDetailRepository.save(purchaseDetail);

    }

    @Override
    public Page<PurchaseDetailResponse> getAllPurchaseDetails(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<PurchaseDetail> purchaseDetailPage=purchaseDetailRepository.findAll(pageRequest);

        return purchaseDetailPage.map(purchaseDetailMapper::toPurchaseDetailResponse);
    }

    @Override
    public PurchaseDetailResponse getPurchaseDetailByUuid(String uuid) {
        PurchaseDetail purchaseDetail = purchaseDetailRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("uuid = %s not found", uuid))
        );
        return purchaseDetailMapper.toPurchaseDetailResponse(purchaseDetail);
    }

    @Override
    public PurchaseDetailResponse updateByPurchaseDetailUuid(String uuid, PurchaseDetailRequestUpdate purchaseDetailRequestUpdate) {
        PurchaseDetail purchaseDetail = purchaseDetailRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("uuid = %s not found", uuid))
        );
        purchaseDetailMapper.updatePurchaseDetailRequest(purchaseDetail,purchaseDetailRequestUpdate);
        purchaseDetailRepository.save(purchaseDetail);
        return purchaseDetailMapper.toPurchaseDetailResponse(purchaseDetail);
    }

    @Override
    public void deleteByPurchaseDetailUuid(String uuid) {
        PurchaseDetail purchaseDetail = purchaseDetailRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("uuid = %s not found", uuid))
        );

        purchaseDetailRepository.delete(purchaseDetail);
    }
}

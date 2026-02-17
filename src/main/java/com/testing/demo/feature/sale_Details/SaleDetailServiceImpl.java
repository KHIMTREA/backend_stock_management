package com.testing.demo.feature.sale_Details;


import com.testing.demo.domain.Customer;
import com.testing.demo.domain.Product;
import com.testing.demo.domain.Sale;
import com.testing.demo.domain.SaleDetail;
import com.testing.demo.feature.customer.CustomerRepository;
import com.testing.demo.feature.product.ProductRepository;
import com.testing.demo.feature.sale.SaleRepository;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequest;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsRequestUpdate;
import com.testing.demo.feature.sale_Details.dto.SaleDetailsResponse;
import com.testing.demo.mapper.SaleDetailsMapper;
import com.testing.demo.mapper.SaleMapper;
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
public class SaleDetailServiceImpl implements SaleDetailsService {
    private final SaleDetailsRepository saleDetailsRepository;
    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final SaleDetailsMapper saleDetailsMapper;


    @Override
    public void createSaleDetail(SaleDetailsRequest saleDetailsRequest) {
        Sale sale=saleRepository.findById(saleDetailsRequest.saleId()).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleId = %s not found", saleDetailsRequest.saleId()))
        );

        Product product=productRepository.findById(saleDetailsRequest.productId()).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("productId = %s not found", saleDetailsRequest.productId()))
        );

        SaleDetail saleDetail=saleDetailsMapper.fromSaleDetailRequest(saleDetailsRequest);
        saleDetail.setUuid(UUID.randomUUID().toString());

        saleDetailsRepository.save(saleDetail);

    }

    @Override
    public Page<SaleDetailsResponse> getAllSaleDetails(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<SaleDetail> saleDetailPage=saleDetailsRepository.findAll(pageRequest);
        return saleDetailPage.map(saleDetailsMapper::toSaleDetailResponse);
    }

    @Override
    public SaleDetailsResponse getSaleDetailByUuid(String uuid) {
        SaleDetail saleDetail=saleDetailsRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleDetailId = %s not found", uuid))
        );

        return saleDetailsMapper.toSaleDetailResponse(saleDetail);
    }

    @Override
    public SaleDetailsResponse updateBySaleDetailUuid(String uuid, SaleDetailsRequestUpdate saleDetailsRequestUpdate) {
        SaleDetail saleDetail=saleDetailsRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleDetailId = %s not found", uuid))
        );
        saleDetailsMapper.updateSaleDetailRequest(saleDetail,saleDetailsRequestUpdate);
        saleDetailsRepository.save(saleDetail);
        return saleDetailsMapper.toSaleDetailResponse(saleDetail);
    }

    @Override
    public void deleteBySaleDetailUuid(String uuid) {
        SaleDetail saleDetail=saleDetailsRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleDetailId = %s not found", uuid))
        );
        saleDetailsRepository.delete(saleDetail);
    }
}

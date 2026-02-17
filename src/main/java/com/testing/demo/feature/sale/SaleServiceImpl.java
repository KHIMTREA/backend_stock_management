package com.testing.demo.feature.sale;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Customer;
import com.testing.demo.domain.Product;
import com.testing.demo.domain.Sale;
import com.testing.demo.feature.category.CategoryRepository;
import com.testing.demo.feature.customer.CustomerRepository;
import com.testing.demo.feature.sale.dto.SaleRequest;
import com.testing.demo.feature.sale.dto.SaleRequestUpdate;
import com.testing.demo.feature.sale.dto.SaleResponse;
import com.testing.demo.mapper.ProductMapper;
import com.testing.demo.mapper.SaleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SaleServiceImpl implements SaleService {
    private final SaleRepository saleRepository;
    private final CustomerRepository customerRepository;
    private final SaleMapper saleMapper;

    @Override
    public void createSale(SaleRequest saleRequest) {
        Customer customer=customerRepository.findById(saleRequest.customerId()).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("customerId = %s not found", saleRequest.customerId()))
        );
        Sale sale=saleMapper.fromSaleRequest(saleRequest);
        sale.setCustomer(customer);
        sale.setUuid(UUID.randomUUID().toString());
        LocalDateTime now=LocalDateTime.now();
        sale.setOrderDate(now);
        saleRepository.save(sale);

    }

    @Override
    public Page<SaleResponse> getAllSales(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Sale> salePage=saleRepository.findAll(pageRequest);

        return salePage.map(saleMapper::toSaleResponse);
    }

    @Override
    public SaleResponse getSaleByUuid(String uuid) {
        Sale sale=saleRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleUuid = %s not found", uuid))

        );
        return saleMapper.toSaleResponse(sale);
    }

    @Override
    public SaleResponse updateBySaleUuid(String uuid, SaleRequestUpdate saleRequestUpdate) {
        Sale sale=saleRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleUuid = %s not found", uuid))

        );
        saleMapper.updateSaleRequest(sale,saleRequestUpdate);
        saleRepository.save(sale);
        return saleMapper.toSaleResponse(sale);
    }

    @Override
    public void deleteBySaleUuid(String uuid) {
        Sale sale=saleRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleUuid = %s not found", uuid))

        );

        saleRepository.delete(sale);
    }
}

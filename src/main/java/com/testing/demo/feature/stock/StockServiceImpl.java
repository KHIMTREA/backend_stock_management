package com.testing.demo.feature.stock;


import com.testing.demo.domain.Product;
import com.testing.demo.domain.Stock;
import com.testing.demo.feature.product.ProductRepository;
import com.testing.demo.feature.stock.dto.StockRequest;
import com.testing.demo.feature.stock.dto.StockRequestUpdate;
import com.testing.demo.feature.stock.dto.StockResponse;
import com.testing.demo.mapper.StockMapper;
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
public class StockServiceImpl implements StockService{
    private final StockRepository stockRepository;
    private final ProductRepository productRepository;
    private final StockMapper stockMapper;



    @Override
    public void createStock(StockRequest stockRequest) {
        Product product=productRepository.findById(stockRequest.productId()).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("CategoryId = %s not found", stockRequest.productId()))
        );
        Stock stock=stockMapper.fromStockRequest(stockRequest);
        stock.setProduct(product);
        LocalDateTime now = LocalDateTime.now();
        stock.setCreatedAt(now);
//        if(stock.getMovementType() != MovementType.IN || stock.getMovementType() != MovementType.OUT || stock.getMovementType() != MovementType.ADJUST){
//            System.out.println("stock must be have value instance of MovementType");
//        }
        stock.setUuid(UUID.randomUUID().toString());
        stockRepository.save(stock);




    }

    @Override
    public Page<StockResponse> getAllStocks(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Stock> stockPage=stockRepository.findAll(pageRequest);
        return stockPage.map(stockMapper::toStockResponse);
    }

    @Override
    public StockResponse getStockByUuid(String uuid) {
        Stock stock=stockRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Stock = %s not found", uuid))
        );

        return stockMapper.toStockResponse(stock);
    }

    @Override
    public StockResponse updateByStockUuid(String uuid, StockRequestUpdate stockRequestUpdate) {
        Stock stock=stockRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Stock = %s not found", uuid))
        );
        stockMapper.updateStockRequest(stock,stockRequestUpdate);
        stockRepository.save(stock);
        return stockMapper.toStockResponse(stock);
    }

    @Override
    public void deleteByStockUuid(String uuid) {
        Stock stock=stockRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Stock = %s not found", uuid))
        );
        stockRepository.delete(stock);
    }
}

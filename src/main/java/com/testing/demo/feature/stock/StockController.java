package com.testing.demo.feature.stock;


import com.testing.demo.feature.stock.dto.StockRequest;
import com.testing.demo.feature.stock.dto.StockRequestUpdate;
import com.testing.demo.feature.stock.dto.StockResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/stock")
public class StockController {
    private final StockService stockService;
    @PostMapping()
    public void createStock(@Valid @RequestBody StockRequest stockRequest){
        stockService.createStock(stockRequest);
    }

    @GetMapping
    public Page<StockResponse> getAllStocks(@RequestParam(defaultValue = "0") int pageNumber,
                                            @RequestParam(defaultValue = "25") int pageSize){
        return stockService.getAllStocks(pageNumber,pageSize);
    }

    @GetMapping("/{uuid}")
    public StockResponse getStockByUuid(@PathVariable String uuid){
        return stockService.getStockByUuid(uuid);
    }


    @PatchMapping("/{uuid}")
    public StockResponse updateByStockUuid(@PathVariable String uuid,@Valid @RequestBody StockRequestUpdate stockRequestUpdate){
        return stockService.updateByStockUuid(uuid,stockRequestUpdate);
    }

    @DeleteMapping("/{uuid}")
    public void deleteByStockUuid(@PathVariable String uuid){
        stockService.deleteByStockUuid(uuid);
    }

}

package com.testing.demo.feature.purchase;


import com.testing.demo.feature.purchase.dto.PurchaseRequest;
import com.testing.demo.feature.purchase.dto.PurchaseRequestUpdate;
import com.testing.demo.feature.purchase.dto.PurchaseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/purchase")
public class PurchaseController {
    private final PurchaseService purchaseService;
    @PostMapping()
    public void createPurchase(@Valid @RequestBody PurchaseRequest purchaseRequest){
        purchaseService.createPurchase(purchaseRequest);
    }

    @GetMapping()
    public Page<PurchaseResponse> getAllPurchases(@RequestParam(defaultValue = "0") int pageNumber,
                                                 @RequestParam(defaultValue = "25") int pageSize){
        return purchaseService.getAllPurchases(pageNumber,pageSize);
    }


    @GetMapping("/{uuid}")
    public PurchaseResponse getPurchaseByUuid(@PathVariable String uuid) {
        return purchaseService.getPurchaseByUuid(uuid);
    }

@PatchMapping("/{uuid}")
    public PurchaseResponse updateByPurchaseUuid(@PathVariable String uuid, @Valid @RequestBody PurchaseRequestUpdate purchaseRequestUpdate){
        return purchaseService.updateByPurchaseUuid(uuid,purchaseRequestUpdate);
    }


    @DeleteMapping("/{uuid}")
    public void deleteByPurchaseUuid(@PathVariable String uuid){
        purchaseService.deleteByPurchaseUuid(uuid);
    }


}

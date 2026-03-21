package com.testing.demo.feature.purchase_detail;


import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequest;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailRequestUpdate;
import com.testing.demo.feature.purchase_detail.dto.PurchaseDetailResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
    @RequestMapping("/api/v1/purchase_detail")
public class PurchaseDetailController {
    private final PurchaseDetailService purchaseDetailService;
    @PostMapping()
    public void createPurchaseDetail(@Valid @RequestBody PurchaseDetailRequest purchaseDetailRequest){
        purchaseDetailService.createPurchaseDetail(purchaseDetailRequest);
    }

    @GetMapping()
    public Page<PurchaseDetailResponse> getAllPurchaseDetails(@RequestParam(defaultValue = "0") int pageNumber,
                                                        @RequestParam(defaultValue = "25") int pageSize){
        return purchaseDetailService.getAllPurchaseDetails(pageNumber,pageSize);
    }


    @GetMapping("/{uuid}")
    public PurchaseDetailResponse getPurchaseDetailByUuid(@PathVariable String uuid) {
        return purchaseDetailService.getPurchaseDetailByUuid(uuid);
    }

@PatchMapping("/{uuid}")
    public PurchaseDetailResponse updateByPurchaseDetailUuid(@PathVariable String uuid, @Valid @RequestBody PurchaseDetailRequestUpdate purchaseDetailRequestUpdate){
        return purchaseDetailService.updateByPurchaseDetailUuid(uuid,purchaseDetailRequestUpdate);
    }


    @DeleteMapping("/{uuid}")
    public void deleteByPurchaseDetailUuid(@PathVariable String uuid){
        purchaseDetailService.deleteByPurchaseDetailUuid(uuid);
    }


}

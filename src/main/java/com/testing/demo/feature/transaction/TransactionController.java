package com.testing.demo.feature.transaction;


import com.testing.demo.feature.transaction.dto.TransactionRequest;
import com.testing.demo.feature.transaction.dto.TransactionRequestUpdate;
import com.testing.demo.feature.transaction.dto.TransactionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/transaction")
public class TransactionController {
    private final TransactionService transactionService;
    @PostMapping()
    public void createTransaction(@Valid @RequestBody TransactionRequest transactionRequest){
        transactionService.createTransaction(transactionRequest);
    }

    @GetMapping()
    public Page<TransactionResponse> getAllTransactions(@RequestParam(defaultValue = "0") int pageNumber,
                                                           @RequestParam(defaultValue = "25") int pageSize){
        return transactionService.getAllTransactions(pageNumber,pageSize);
    }


    @GetMapping("/{uuid}")
    public TransactionResponse getTransactionByUuid(@PathVariable String uuid) {
        return transactionService.getTransactionByUuid(uuid);
    }

@PatchMapping("/{uuid}")
    public TransactionResponse updateByTransactionUuid(@PathVariable String uuid, @Valid @RequestBody TransactionRequestUpdate transactionRequestUpdate){
        return transactionService.updateByTransactionUuid(uuid,transactionRequestUpdate);
    }


    @DeleteMapping("/{uuid}")
    public void deleteByTransactionUuid(@PathVariable String uuid){
        transactionService.deleteByTransactionUuid(uuid);
    }


}

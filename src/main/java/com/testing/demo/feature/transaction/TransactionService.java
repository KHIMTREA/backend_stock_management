package com.testing.demo.feature.transaction;


import com.testing.demo.feature.transaction.dto.TransactionRequest;
import com.testing.demo.feature.transaction.dto.TransactionRequestUpdate;
import com.testing.demo.feature.transaction.dto.TransactionResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component

public interface TransactionService {
    void createTransaction(TransactionRequest transactionRequest);
    Page<TransactionResponse> getAllTransactions(int pageNumber, int pageSize);
    TransactionResponse getTransactionByUuid(String uuid);
    TransactionResponse updateByTransactionUuid(String uuid, TransactionRequestUpdate transactionRequestUpdate);
    void deleteByTransactionUuid (String uuid);



}

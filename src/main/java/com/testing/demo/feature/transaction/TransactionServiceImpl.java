package com.testing.demo.feature.transaction;


import com.testing.demo.domain.*;
import com.testing.demo.feature.customer.CustomerRepository;
import com.testing.demo.feature.product.ProductRepository;
import com.testing.demo.feature.purchase.PurchaseRepository;
import com.testing.demo.feature.supplier.SupplierRepository;
import com.testing.demo.feature.transaction.dto.TransactionRequest;
import com.testing.demo.feature.transaction.dto.TransactionRequestUpdate;
import com.testing.demo.feature.transaction.dto.TransactionResponse;
import com.testing.demo.mapper.PurchaseDetailMapper;
import com.testing.demo.mapper.TransactionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {


    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final SupplierRepository supplierRepository;
    private final CustomerRepository customerRepository;





    @Override
    public void createTransaction(TransactionRequest transactionRequest) {
        Customer customer=customerRepository.findById(transactionRequest.customerId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("customerId = %s not found", transactionRequest.customerId()))

        );

        Supplier supplier=supplierRepository.findById(transactionRequest.supplierId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("supplierId = %s not found", transactionRequest.supplierId()))
        );


        Transaction transaction=transactionMapper.fromTransactionRequest(transactionRequest);
        transaction.setUuid(UUID.randomUUID().toString());
        transaction.setCustomer(customer);
        transaction.setSupplier(supplier);
        transactionRepository.save(transaction);

    }


    @Override
    public Page<TransactionResponse> getAllTransactions(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Transaction> transactionPage=transactionRepository.findAll(pageRequest);
        return transactionPage.map(transactionMapper::toTransactionResponse);
    }

    @Override
    public TransactionResponse getTransactionByUuid(String uuid) {
        Transaction transaction=transactionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("uuid = %s not found", uuid))
        );

        return transactionMapper.toTransactionResponse(transaction);
    }

    @Override
    public TransactionResponse updateByTransactionUuid(String uuid, TransactionRequestUpdate transactionRequestUpdate) {
        Transaction transaction=transactionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("uuid = %s not found", uuid))
        );

        transactionMapper.updateTransactionRequest(transaction,transactionRequestUpdate);
        transactionRepository.save(transaction);

        return transactionMapper.toTransactionResponse(transaction);
    }

    @Override
    public void deleteByTransactionUuid(String uuid) {
        Transaction transaction=transactionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("uuid = %s not found", uuid))
        );

        transactionRepository.delete(transaction);
    }
}

package com.testing.demo.mapper;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Transaction;
import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import com.testing.demo.feature.transaction.dto.TransactionRequest;
import com.testing.demo.feature.transaction.dto.TransactionRequestUpdate;
import com.testing.demo.feature.transaction.dto.TransactionResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface TransactionMapper {
    Transaction fromTransactionRequest(TransactionRequest transactionRequest);
    TransactionResponse toTransactionResponse(Transaction transaction);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateTransactionRequest(@MappingTarget Transaction transaction, TransactionRequestUpdate transactionRequestUpdate);
}

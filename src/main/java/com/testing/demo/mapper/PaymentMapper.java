package com.testing.demo.mapper;


import com.testing.demo.domain.Payment;
import com.testing.demo.domain.Stock;
import com.testing.demo.feature.payment.dto.PaymentRequest;
import com.testing.demo.feature.payment.dto.PaymentRequestUpdate;
import com.testing.demo.feature.payment.dto.PaymentResponse;
import com.testing.demo.feature.stock.dto.StockRequest;
import com.testing.demo.feature.stock.dto.StockRequestUpdate;
import com.testing.demo.feature.stock.dto.StockResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface PaymentMapper {
    Payment fromPaymentRequest(PaymentRequest paymentRequest);
    PaymentResponse toPaymentResponse(Payment payment);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updatePaymentRequest(@MappingTarget Payment payment, PaymentRequestUpdate paymentRequestUpdate);
}

package com.testing.demo.feature.payment.dto;

import java.time.LocalDate;

public record PaymentResponse(
        Long payment_id,
        String uuid,
        Long saleId,


        String paymentMethod,


        Double amount,


        LocalDate paymentDate
) {
}

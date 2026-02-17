package com.testing.demo.feature.payment;



import com.testing.demo.feature.payment.dto.PaymentRequest;
import com.testing.demo.feature.payment.dto.PaymentRequestUpdate;
import com.testing.demo.feature.payment.dto.PaymentResponse;
import org.springframework.data.domain.Page;

public interface PaymentService {
    void createPayment(PaymentRequest paymentRequest);
    Page<PaymentResponse> getAllPayments(int pageNumber, int pageSize);
    PaymentResponse getPaymentByUuid(String uuid);
    PaymentResponse updateByPaymentUuid(String uuid, PaymentRequestUpdate paymentRequestUpdate);
    void deleteByPaymentUuid (String uuid);



}

package com.testing.demo.feature.payment;


import com.testing.demo.domain.Category;
import com.testing.demo.domain.Payment;
import com.testing.demo.domain.Sale;
import com.testing.demo.feature.payment.dto.PaymentRequest;
import com.testing.demo.feature.payment.dto.PaymentRequestUpdate;
import com.testing.demo.feature.payment.dto.PaymentResponse;
import com.testing.demo.feature.sale.SaleRepository;
import com.testing.demo.mapper.CategoryMapper;
import com.testing.demo.mapper.PaymentMapper;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentMapper paymentMapper;
    private final SaleRepository saleRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public void createPayment(PaymentRequest paymentRequest) {
        Sale sale=saleRepository.findById(paymentRequest.saleId()).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("SaleId = %s not found", paymentRequest.saleId()))
        );
        Payment payment=new Payment();
        LocalDateTime now = LocalDateTime.now();
        payment.setPaymentDate(now);
        payment.setUuid(UUID.randomUUID().toString());
        paymentMapper.fromPaymentRequest(paymentRequest);
        paymentRepository.save(payment);




    }

    @Override
    public Page<PaymentResponse> getAllPayments(int pageNumber, int pageSize) {
        PageRequest pageRequest=PageRequest.of(pageNumber,pageSize);
        Page<Payment> paymentPage =paymentRepository.findAll(pageRequest);

        return paymentPage.map(paymentMapper::toPaymentResponse);
    }

    @Override
    public PaymentResponse getPaymentByUuid(String uuid) {

        Payment payment=paymentRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("PaymentUuId = %s not found",uuid))
        );
        return paymentMapper.toPaymentResponse(payment);

    }

    @Override
    public PaymentResponse updateByPaymentUuid(String uuid, PaymentRequestUpdate paymentRequestUpdate) {
        Payment payment=paymentRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("PaymentUuId = %s not found",uuid))
        );
        paymentMapper.updatePaymentRequest(payment,paymentRequestUpdate);
        paymentRepository.save(payment);
        return paymentMapper.toPaymentResponse(payment);
    }

    @Override
    public void deleteByPaymentUuid(String uuid) {
        Payment payment=paymentRepository.findByUuid(uuid).orElseThrow(
                ()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("PaymentUuId = %s not found",uuid))
        );
        paymentRepository.delete(payment);
    }
}

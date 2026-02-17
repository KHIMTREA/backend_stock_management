package com.testing.demo.feature.payment;


import com.testing.demo.feature.payment.dto.PaymentRequest;
import com.testing.demo.feature.payment.dto.PaymentRequestUpdate;
import com.testing.demo.feature.payment.dto.PaymentResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payment")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping()
    public void createPayment(@Valid @RequestBody PaymentRequest paymentRequest) {
        paymentService.createPayment(paymentRequest);
    }

    @GetMapping("/{uuid}")
    public PaymentResponse getPaymentByUuid(@PathVariable String uuid) {
        return paymentService.getPaymentByUuid(uuid);
    }

    @GetMapping()
    public Page<PaymentResponse> getAllPayments(@RequestParam(defaultValue = "0") int pageNumber,
                                                  @RequestParam(defaultValue = "25") int pageSize){
        return paymentService.getAllPayments(pageNumber,pageSize);
    }
    @PatchMapping("/{uuid}")
    public PaymentResponse updateByPaymentUuid(@PathVariable String uuid, @Valid @RequestBody PaymentRequestUpdate paymentRequestUpdate){
        return paymentService.updateByPaymentUuid(uuid,paymentRequestUpdate);
    }

    @DeleteMapping("/{uuid}")
    public void deleteByPaymentUuid(@PathVariable String uuid){
        paymentService.deleteByPaymentUuid(uuid);
    }

}

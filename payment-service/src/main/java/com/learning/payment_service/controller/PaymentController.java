package com.learning.payment_service.controller;

import com.learning.payment_service.dto.PaymentRequest;
import com.learning.payment_service.dto.PaymentResponse;
import com.learning.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponse createPayment(
            @RequestBody PaymentRequest request) {

        log.info(
                "Received payment request. paymentId={}, amount={}, currency={}",
                request.paymentId(),
                request.amount(),
                request.currency()
        );

        return paymentService.processPayment(request);
    }
}
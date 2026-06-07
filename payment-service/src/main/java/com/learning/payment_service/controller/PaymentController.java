package com.learning.payment_service.controller;

import com.learning.payment_service.common.event.PaymentEvent;
import com.learning.payment_service.producer.PaymentProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentProducer paymentProducer;

    @PostMapping
    public String createPayment(@RequestBody PaymentEvent event) {

        paymentProducer.publish(event); // ✅ correct method

        return "Payment event published successfully";
    }
}
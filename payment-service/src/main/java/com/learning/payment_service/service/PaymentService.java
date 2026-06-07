package com.learning.payment_service.service;

import com.learning.payment_service.common.event.PaymentEvent;
import com.learning.payment_service.dto.PaymentRequest;
import com.learning.payment_service.dto.PaymentResponse;
import com.learning.payment_service.producer.PaymentProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentProducer paymentProducer;

    public PaymentResponse processPayment(
            PaymentRequest request) {

        log.info(
                "Processing payment. paymentId={}",
                request.paymentId()
        );

        PaymentEvent event = new PaymentEvent(
                request.paymentId(),
                request.amount(),
                request.currency(),
                "RECEIVED"
        );

        paymentProducer.publish(event);

        return new PaymentResponse(
                request.paymentId(),
                "RECEIVED"
        );
    }
}
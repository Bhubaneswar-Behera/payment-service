package com.learning.payment_service.dto;

public record PaymentResponse(
        String paymentId,
        String status
) {
}
package com.learning.payment_service.dto;

import java.math.BigDecimal;

public record PaymentRequest(
        String paymentId,
        BigDecimal amount,
        String currency
) {
}
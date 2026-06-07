package com.learning.payment_service.event;

import java.math.BigDecimal;

public record PaymentEvent(
        String paymentId,
        BigDecimal amount,
        String currency,
        String status
) {
}
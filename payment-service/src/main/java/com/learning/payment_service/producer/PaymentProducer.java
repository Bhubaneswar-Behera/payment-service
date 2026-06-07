package com.learning.payment_service.producer;

import com.learning.payment_service.common.event.PaymentEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentProducer {

    private static final String TOPIC = "payment-events";

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    // ✅ FIXED METHOD NAME (use publish everywhere)
    public void publish(PaymentEvent event) {

        log.info("🚀 Publishing payment event: {}", event.getPaymentId());
        event.setStatus("RECEIVED");

        kafkaTemplate.send(TOPIC, event.getPaymentId(), event)
                .whenComplete((result, ex) -> {

                    if (ex == null) {
                        log.info(
                                "✅ Message sent successfully | topic={} | partition={} | offset={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset()
                        );
                    } else {
                        log.error("❌ Failed to send message", ex);
                    }
                });
    }
}
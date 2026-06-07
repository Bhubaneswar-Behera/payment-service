package com.learning.payment_service.producer;

import com.learning.payment_service.event.PaymentEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentProducer {

    private static final String TOPIC = "payment-events";

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public void publish(PaymentEvent event) {

        log.info(
                "Publishing payment event. paymentId={}",
                event.paymentId()
        );

        kafkaTemplate.send(TOPIC, event.paymentId(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish event", ex);
                    } else {
                        log.info(
                                "Published to topic={}, partition={}, offset={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset()
                        );
                    }
                });

        log.info(
                "Payment event published successfully. paymentId={}",
                event.paymentId()
        );
    }
}
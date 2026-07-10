package pe.tecsup.project.lms.payment_service.infrastructure.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${payment.topic}")
    private String topic;

    public void sendPaymentEvent(PaymentEvent event) {
        kafkaTemplate.send(topic, event.id().toString(), event);
    }
}
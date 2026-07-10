package pe.tecsup.project.lms.payment_service.infrastructure.kafka;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentEvent(
        String event,
        Long id,
        Long enrollmentId,
        BigDecimal amount,
        String status,
        LocalDateTime paidAt,
        Long timestamp
) {
}
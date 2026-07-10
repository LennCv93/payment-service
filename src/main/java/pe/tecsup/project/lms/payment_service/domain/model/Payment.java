package pe.tecsup.project.lms.payment_service.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Random;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    public Long id;
    public Long enrollmentId;
    public BigDecimal amount;
    public String status;
    public LocalDateTime paidAt;

    public static Payment create(Long enrollmentId, BigDecimal amount, String status) {
        Payment payment = new Payment();
        payment.enrollmentId = enrollmentId;
        payment.amount = amount;
        payment.status = status;
        payment.paidAt = LocalDateTime.now();

        return payment;
    }


    public static String generateRandomStatus() {
        Random random = new Random();
        return random.nextBoolean() ? "APPROVED" : "REJECTED";
    }
}

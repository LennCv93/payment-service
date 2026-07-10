package pe.tecsup.project.lms.payment_service.infrastructure.web.dto;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@Builder
public class PaymentResponse {
    public Long id;
    public Long enrollmentId;
    public BigDecimal amount;
    public String status;
    public LocalDateTime paidAt;
}

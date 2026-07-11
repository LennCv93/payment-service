package pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment.response;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class FindEnrollmentByIdResponse {
    public Long id;
    public Long userId;
    public Long courseId;
    public String status;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
}

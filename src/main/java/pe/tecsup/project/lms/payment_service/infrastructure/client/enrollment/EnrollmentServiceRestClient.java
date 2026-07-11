package pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import pe.tecsup.project.lms.payment_service.application.port.outbound.ExternalEnrollmentClient;
import pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment.request.FindEnrollmentByIdRequest;
import pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment.response.FindEnrollmentByIdResponse;

@Component
@RequiredArgsConstructor
@Slf4j
public class EnrollmentServiceRestClient implements ExternalEnrollmentClient {

    private final RestTemplate restTemplate;

    @Value("${api.base.url.enrollment-api}")
    private String enrollmentBaseUrl;

    @Override
    public FindEnrollmentByIdResponse findById(FindEnrollmentByIdRequest request) {
        String url = enrollmentBaseUrl + "/api/enrollments/" + request.id;

        try {
            return restTemplate.getForObject(url, FindEnrollmentByIdResponse.class);
        } catch (Exception e) {
            log.error("Error calling Enrollment Service: {}", e.getMessage());
            throw new RuntimeException("Error calling Enrollment Service: " + e.getMessage());
        }
    }
}

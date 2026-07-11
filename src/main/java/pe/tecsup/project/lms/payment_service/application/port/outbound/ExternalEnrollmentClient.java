package pe.tecsup.project.lms.payment_service.application.port.outbound;

import pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment.request.FindEnrollmentByIdRequest;
import pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment.response.FindEnrollmentByIdResponse;

public interface ExternalEnrollmentClient {

    FindEnrollmentByIdResponse findById(FindEnrollmentByIdRequest request);
}

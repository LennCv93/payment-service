package pe.tecsup.project.lms.payment_service.domain.repository;

import pe.tecsup.project.lms.payment_service.domain.model.Payment;

public interface PaymentRepository {

    Payment save (Payment payment);

    Payment findById(Long id);
}

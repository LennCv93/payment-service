package pe.tecsup.project.lms.payment_service.application.usescases;

import pe.tecsup.project.lms.payment_service.domain.model.Payment;

import java.math.BigDecimal;

public interface CreatePaymentUseCase {

    Payment execute(Long enrollmentId, BigDecimal amount);
}

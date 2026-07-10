package pe.tecsup.project.lms.payment_service.application.usescases;

import pe.tecsup.project.lms.payment_service.domain.model.Payment;

public interface FindPaymentByIdUseCase {

    Payment execute(Long id);
}

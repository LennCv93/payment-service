package pe.tecsup.project.lms.payment_service.application;

import lombok.RequiredArgsConstructor;
import pe.tecsup.project.lms.payment_service.application.usescases.FindPaymentByIdUseCase;
import pe.tecsup.project.lms.payment_service.domain.model.Payment;
import pe.tecsup.project.lms.payment_service.domain.repository.PaymentRepository;

@RequiredArgsConstructor
public class FindPaymentByIdUseCaseImpl implements FindPaymentByIdUseCase {

    public final PaymentRepository paymentRepository;

    @Override
    public Payment execute(Long id) {
        return paymentRepository.findById(id);
    }
}

package pe.tecsup.project.lms.payment_service.application;

import lombok.RequiredArgsConstructor;
import pe.tecsup.project.lms.payment_service.application.port.outbound.ExternalEnrollmentClient;
import pe.tecsup.project.lms.payment_service.application.usescases.CreatePaymentUseCase;
import pe.tecsup.project.lms.payment_service.domain.model.Payment;
import pe.tecsup.project.lms.payment_service.domain.repository.PaymentRepository;
import pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment.request.FindEnrollmentByIdRequest;
import pe.tecsup.project.lms.payment_service.infrastructure.client.enrollment.response.FindEnrollmentByIdResponse;
import pe.tecsup.project.lms.payment_service.infrastructure.kafka.KafkaEvent;
import pe.tecsup.project.lms.payment_service.infrastructure.kafka.PaymentEvent;
import pe.tecsup.project.lms.payment_service.infrastructure.kafka.PaymentProducer;

import java.math.BigDecimal;
import java.util.Date;

@RequiredArgsConstructor
public class CreatePaymentUseCaseImpl implements CreatePaymentUseCase {

    public final PaymentRepository paymentRepository;
    public final PaymentProducer paymentProducer;
    public final ExternalEnrollmentClient externalEnrollmentClient;

    @Override
    public Payment execute(Long enrollmentId, BigDecimal amount) {
        String status = Payment.generateRandomStatus();
        Payment payment = Payment.create(enrollmentId, amount, status);

        FindEnrollmentByIdResponse enrollmentResponse = externalEnrollmentClient.findById(new FindEnrollmentByIdRequest(enrollmentId));

        Payment paymentSaved = paymentRepository.save(payment);

        PaymentEvent event = new PaymentEvent(
            KafkaEvent.PAYMENT_STATUS_EVENT.name(),
            paymentSaved.id,
            enrollmentResponse.id,
            paymentSaved.amount,
            paymentSaved.status,
            paymentSaved.paidAt,
            new Date().getTime()
        );

        paymentProducer.sendPaymentEvent(event);

        return paymentSaved;
    }
}

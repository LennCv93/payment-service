package pe.tecsup.project.lms.payment_service.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pe.tecsup.project.lms.payment_service.application.CreatePaymentUseCaseImpl;
import pe.tecsup.project.lms.payment_service.application.FindPaymentByIdUseCaseImpl;
import pe.tecsup.project.lms.payment_service.application.usescases.CreatePaymentUseCase;
import pe.tecsup.project.lms.payment_service.application.usescases.FindPaymentByIdUseCase;
import pe.tecsup.project.lms.payment_service.domain.repository.PaymentRepository;
import pe.tecsup.project.lms.payment_service.infrastructure.kafka.PaymentProducer;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreatePaymentUseCase createPaymentUseCase (PaymentRepository paymentRepository, PaymentProducer paymentProducer) {
        return new CreatePaymentUseCaseImpl(paymentRepository, paymentProducer);
    }

    @Bean
    public FindPaymentByIdUseCase findEnrollmentByIdUseCase (PaymentRepository paymentRepository) {
        return new FindPaymentByIdUseCaseImpl(paymentRepository);
    }
}

package pe.tecsup.project.lms.payment_service.infrastructure.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.tecsup.project.lms.payment_service.domain.model.Payment;
import pe.tecsup.project.lms.payment_service.domain.repository.PaymentRepository;
import pe.tecsup.project.lms.payment_service.infrastructure.persistence.entity.PaymentEntity;
import pe.tecsup.project.lms.payment_service.infrastructure.persistence.mapper.PaymentMapper;
import pe.tecsup.project.lms.payment_service.infrastructure.persistence.repository.PaymentJpaRepository;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentRepository {

    public final PaymentJpaRepository paymentJpaRepository;

    @Override
    public Payment save(Payment payment) {
        PaymentEntity entity = paymentJpaRepository.save(PaymentMapper.toEntity(payment));

        return PaymentMapper.toDomain(entity);
    }

    @Override
    public Payment findById(Long id) {
        Optional<PaymentEntity> entity = paymentJpaRepository.findById(id);

        if (entity.isEmpty()) throw new IllegalArgumentException("Payment " + id + "not found");

        return PaymentMapper.toDomain(entity.get());
    }
}

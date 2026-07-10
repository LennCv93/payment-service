package pe.tecsup.project.lms.payment_service.infrastructure.persistence.mapper;

import pe.tecsup.project.lms.payment_service.domain.model.Payment;
import pe.tecsup.project.lms.payment_service.infrastructure.persistence.entity.PaymentEntity;

public class PaymentMapper {

    public static PaymentEntity toEntity(Payment payment) {
        return PaymentEntity.builder()
                .enrollmentId(payment.enrollmentId)
                .amount(payment.amount)
                .status(payment.status)
                .paidAt(payment.paidAt)
                .build();
    }

    public static Payment toDomain(PaymentEntity entity){
        return  Payment.builder()
                .id(entity.id)
                .enrollmentId(entity.enrollmentId)
                .amount(entity.amount)
                .status(entity.status)
                .paidAt(entity.paidAt)
                .build();
    }
}

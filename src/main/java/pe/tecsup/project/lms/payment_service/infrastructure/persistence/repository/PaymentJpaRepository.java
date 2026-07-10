package pe.tecsup.project.lms.payment_service.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.tecsup.project.lms.payment_service.infrastructure.persistence.entity.PaymentEntity;

public interface PaymentJpaRepository extends JpaRepository<PaymentEntity, Long> {
}

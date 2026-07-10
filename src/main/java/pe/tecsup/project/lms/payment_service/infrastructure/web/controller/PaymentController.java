package pe.tecsup.project.lms.payment_service.infrastructure.web.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.tecsup.project.lms.payment_service.application.usescases.CreatePaymentUseCase;
import pe.tecsup.project.lms.payment_service.application.usescases.FindPaymentByIdUseCase;
import pe.tecsup.project.lms.payment_service.domain.model.Payment;
import pe.tecsup.project.lms.payment_service.infrastructure.web.dto.PaymentRequest;
import pe.tecsup.project.lms.payment_service.infrastructure.web.dto.PaymentResponse;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    public final CreatePaymentUseCase createPaymentUseCase;
    public final FindPaymentByIdUseCase findPaymentByIdUseCase;

    @PostMapping
    public ResponseEntity<PaymentResponse> executePayment(@RequestBody PaymentRequest request) {
        Payment payment = createPaymentUseCase.execute(request.enrollmentId, request.amount);

        return ResponseEntity.ok(
                PaymentResponse.builder()
                        .id(payment.id)
                        .enrollmentId(payment.enrollmentId)
                        .amount(payment.amount)
                        .status(payment.status)
                        .paidAt(payment.paidAt)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> executePayment(@PathVariable Long id) {
        Payment payment = findPaymentByIdUseCase.execute(id);

        return ResponseEntity.ok(
                PaymentResponse.builder()
                        .id(payment.id)
                        .enrollmentId(payment.enrollmentId)
                        .amount(payment.amount)
                        .status(payment.status)
                        .paidAt(payment.paidAt)
                        .build()
        );
    }
}

package com.tecsup.lms.payment.application.usecase;

import com.tecsup.lms.common.event.KafkaEventPublisher;
import com.tecsup.lms.common.event.PaymentApprovedEvent;
import com.tecsup.lms.common.event.PaymentRejectedEvent;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@RequiredArgsConstructor
@Slf4j
public class ProcessPaymentUseCase {

    private final PaymentRepository paymentRepository;
    private final KafkaEventPublisher eventPublisher;

    // Simulación: amount > 0 → APPROVED, amount == 0 → REJECTED
    public Payment execute(Long enrollmentId, Long userId, BigDecimal amount) {
        log.debug("Processing payment enrollmentId={} userId={} amount={}", enrollmentId, userId, amount);

        boolean approved = amount.compareTo(BigDecimal.ZERO) > 0;
        String status = approved ? "APPROVED" : "REJECTED";

        Payment payment = Payment.builder()
                .enrollmentId(enrollmentId)
                .amount(amount)
                .status(status)
                .build();

        Payment saved = paymentRepository.save(payment);

        if (approved) {
            eventPublisher.publish(new PaymentApprovedEvent(
                    String.valueOf(saved.getId()),
                    String.valueOf(enrollmentId),
                    String.valueOf(userId),
                    amount
            ));
            log.info("Payment {} APPROVED for enrollment {}", saved.getId(), enrollmentId);
        } else {
            eventPublisher.publish(new PaymentRejectedEvent(
                    String.valueOf(saved.getId()),
                    String.valueOf(enrollmentId),
                    String.valueOf(userId),
                    "Amount must be greater than zero"
            ));
            log.info("Payment {} REJECTED for enrollment {}", saved.getId(), enrollmentId);
        }

        return saved;
    }
}

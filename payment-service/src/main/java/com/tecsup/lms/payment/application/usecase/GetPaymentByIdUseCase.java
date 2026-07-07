package com.tecsup.lms.payment.application.usecase;

import com.tecsup.lms.payment.domain.exception.PaymentException;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class GetPaymentByIdUseCase {

    private final PaymentRepository paymentRepository;

    public Payment execute(Long id) {
        log.debug("Executing GetPaymentByIdUseCase for id={}", id);
        return paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentException("Payment not found with id: " + id));
    }
}

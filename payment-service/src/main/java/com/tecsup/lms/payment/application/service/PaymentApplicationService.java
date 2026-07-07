package com.tecsup.lms.payment.application.service;

import com.tecsup.lms.payment.application.usecase.GetAllPaymentsUseCase;
import com.tecsup.lms.payment.application.usecase.ProcessPaymentUseCase;
import com.tecsup.lms.payment.application.usecase.GetPaymentByIdUseCase;
import com.tecsup.lms.payment.domain.model.Payment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class PaymentApplicationService {

    private final GetAllPaymentsUseCase getAllPaymentsUseCase;
    private final ProcessPaymentUseCase processPaymentUseCase;
    private final GetPaymentByIdUseCase getPaymentByIdUseCase;

    @Transactional(readOnly = true)
    public List<Payment> getAllPayments() {
        return getAllPaymentsUseCase.execute();
    }

    @Transactional
    public Payment processPayment(Long enrollmentId, Long userId, BigDecimal amount) {
        return processPaymentUseCase.execute(enrollmentId, userId, amount);
    }

    @Transactional(readOnly = true)
    public Payment getPaymentById(Long id) {
        return getPaymentByIdUseCase.execute(id);
    }
}

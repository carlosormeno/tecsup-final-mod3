package com.tecsup.lms.payment.application.usecase;

import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class GetAllPaymentsUseCase {

    private final PaymentRepository paymentRepository;

    public List<Payment> execute() {
        return paymentRepository.findAll();
    }
}

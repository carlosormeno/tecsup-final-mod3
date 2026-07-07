package com.tecsup.lms.payment.domain.repository;

import com.tecsup.lms.payment.domain.model.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {

    List<Payment> findAll();

    Payment save(Payment payment);

    Optional<Payment> findById(Long id);
}

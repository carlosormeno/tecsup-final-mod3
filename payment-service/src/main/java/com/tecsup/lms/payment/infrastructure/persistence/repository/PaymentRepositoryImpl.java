package com.tecsup.lms.payment.infrastructure.persistence.repository;

import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;
import com.tecsup.lms.payment.infrastructure.persistence.entity.PaymentEntity;
import com.tecsup.lms.payment.infrastructure.persistence.mapper.PaymentPersistenceMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Slf4j
public class PaymentRepositoryImpl implements PaymentRepository {

    private final JpaPaymentRepository jpaPaymentRepository;
    private final PaymentPersistenceMapper mapper;

    @Override
    public List<Payment> findAll() {
        return mapper.toDomainList(jpaPaymentRepository.findAll());
    }

    @Override
    public Payment save(Payment payment) {
        PaymentEntity entity = mapper.toEntity(payment);
        return mapper.toDomain(jpaPaymentRepository.save(entity));
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return jpaPaymentRepository.findById(id).map(mapper::toDomain);
    }
}

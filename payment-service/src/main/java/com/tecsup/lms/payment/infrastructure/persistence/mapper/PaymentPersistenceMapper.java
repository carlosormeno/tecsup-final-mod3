package com.tecsup.lms.payment.infrastructure.persistence.mapper;

import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.infrastructure.persistence.entity.PaymentEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaymentPersistenceMapper {

    Payment toDomain(PaymentEntity entity);

    PaymentEntity toEntity(Payment payment);

    List<Payment> toDomainList(List<PaymentEntity> entities);
}

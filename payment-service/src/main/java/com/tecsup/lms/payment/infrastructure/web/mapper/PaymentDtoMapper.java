package com.tecsup.lms.payment.infrastructure.web.mapper;

import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.infrastructure.web.dto.PaymentResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaymentDtoMapper {

    PaymentResponse toResponse(Payment payment);

    List<PaymentResponse> toResponseList(List<Payment> payments);
}

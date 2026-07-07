package com.tecsup.lms.common.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentApprovedEvent extends DomainEvent {

    private String paymentId;
    private String enrollmentId;
    private String userId;
    private BigDecimal amount;

    @Override
    public String getKey() {
        return enrollmentId;
    }
}

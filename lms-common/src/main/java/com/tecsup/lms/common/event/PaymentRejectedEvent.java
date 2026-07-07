package com.tecsup.lms.common.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRejectedEvent extends DomainEvent {

    private String paymentId;
    private String enrollmentId;
    private String userId;
    private String reason;

    @Override
    public String getKey() {
        return enrollmentId;
    }
}

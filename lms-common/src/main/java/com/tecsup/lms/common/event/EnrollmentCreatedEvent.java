package com.tecsup.lms.common.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentCreatedEvent extends DomainEvent {

    private String enrollmentId;
    private String userId;
    private String courseId;
    private String status;

    @Override
    public String getKey() {
        return enrollmentId;
    }
}

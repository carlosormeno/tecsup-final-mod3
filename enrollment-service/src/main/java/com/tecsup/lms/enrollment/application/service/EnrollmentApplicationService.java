package com.tecsup.lms.enrollment.application.service;

import com.tecsup.lms.enrollment.application.usecase.*;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class EnrollmentApplicationService {

    private final GetAllEnrollmentsUseCase getAllEnrollmentsUseCase;
    private final GetEnrollmentByIdUseCase getEnrollmentByIdUseCase;
    private final CreateEnrollmentUseCase createEnrollmentUseCase;
    private final UpdateEnrollmentStatusUseCase updateEnrollmentStatusUseCase;
    private final GetEnrollmentsByUserIdUseCase getEnrollmentsByUserIdUseCase;

    @Transactional(readOnly = true)
    public List<Enrollment> getAllEnrollments() {
        return getAllEnrollmentsUseCase.execute();
    }

    @Transactional(readOnly = true)
    public Enrollment getEnrollmentById(Long id) {
        return getEnrollmentByIdUseCase.execute(id);
    }

    @Transactional(readOnly = true)
    public List<Enrollment> getEnrollmentsByUserId(Long userId) {
        return getEnrollmentsByUserIdUseCase.execute(userId);
    }

    @Transactional
    public Enrollment createEnrollment(Long userId, Long courseId) {
        return createEnrollmentUseCase.execute(userId, courseId);
    }

    @Transactional
    public Enrollment updateStatus(Long enrollmentId, String status) {
        return updateEnrollmentStatusUseCase.execute(enrollmentId, status);
    }
}

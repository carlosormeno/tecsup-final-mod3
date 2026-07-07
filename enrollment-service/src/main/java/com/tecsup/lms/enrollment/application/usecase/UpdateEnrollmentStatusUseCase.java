package com.tecsup.lms.enrollment.application.usecase;

import com.tecsup.lms.enrollment.domain.exception.EnrollmentNotFoundException;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class UpdateEnrollmentStatusUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public Enrollment execute(Long enrollmentId, String newStatus) {
        log.debug("Updating enrollment {} to status {}", enrollmentId, newStatus);

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new EnrollmentNotFoundException(enrollmentId));

        enrollment.setStatus(newStatus);
        Enrollment updated = enrollmentRepository.save(enrollment);
        log.info("Enrollment {} updated to {}", enrollmentId, newStatus);

        return updated;
    }
}

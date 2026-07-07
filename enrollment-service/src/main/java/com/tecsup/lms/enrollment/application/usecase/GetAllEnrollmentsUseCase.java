package com.tecsup.lms.enrollment.application.usecase;

import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class GetAllEnrollmentsUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public List<Enrollment> execute() {
        return enrollmentRepository.findAll();
    }
}

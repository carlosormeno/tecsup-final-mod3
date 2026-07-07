package com.tecsup.lms.enrollment.domain.repository;

import com.tecsup.lms.enrollment.domain.model.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository {

    List<Enrollment> findAll();

    Optional<Enrollment> findById(Long id);

    List<Enrollment> findByUserId(Long userId);

    Enrollment save(Enrollment enrollment);

    boolean existsById(Long id);
}

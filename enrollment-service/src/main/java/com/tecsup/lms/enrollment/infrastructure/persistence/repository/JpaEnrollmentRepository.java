package com.tecsup.lms.enrollment.infrastructure.persistence.repository;

import com.tecsup.lms.enrollment.infrastructure.persistence.entity.EnrollmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JpaEnrollmentRepository extends JpaRepository<EnrollmentEntity, Long> {
    List<EnrollmentEntity> findByUserId(Long userId);
}

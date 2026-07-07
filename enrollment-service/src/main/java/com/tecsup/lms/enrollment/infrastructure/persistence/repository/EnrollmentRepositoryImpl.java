package com.tecsup.lms.enrollment.infrastructure.persistence.repository;

import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;
import com.tecsup.lms.enrollment.infrastructure.persistence.entity.EnrollmentEntity;
import com.tecsup.lms.enrollment.infrastructure.persistence.mapper.EnrollmentPersistenceMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Slf4j
public class EnrollmentRepositoryImpl implements EnrollmentRepository {

    private final JpaEnrollmentRepository jpaEnrollmentRepository;
    private final EnrollmentPersistenceMapper mapper;

    @Override
    public List<Enrollment> findAll() {
        return mapper.toDomainList(jpaEnrollmentRepository.findAll());
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return jpaEnrollmentRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Enrollment> findByUserId(Long userId) {
        return mapper.toDomainList(jpaEnrollmentRepository.findByUserId(userId));
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        EnrollmentEntity entity = mapper.toEntity(enrollment);
        return mapper.toDomain(jpaEnrollmentRepository.save(entity));
    }

    @Override
    public boolean existsById(Long id) {
        return jpaEnrollmentRepository.existsById(id);
    }
}

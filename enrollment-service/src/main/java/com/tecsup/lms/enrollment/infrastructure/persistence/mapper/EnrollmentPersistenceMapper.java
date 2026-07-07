package com.tecsup.lms.enrollment.infrastructure.persistence.mapper;

import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.infrastructure.persistence.entity.EnrollmentEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EnrollmentPersistenceMapper {

    Enrollment toDomain(EnrollmentEntity entity);

    EnrollmentEntity toEntity(Enrollment enrollment);

    List<Enrollment> toDomainList(List<EnrollmentEntity> entities);
}

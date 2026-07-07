package com.tecsup.lms.course.infrastructure.persistence.repository;

import com.tecsup.lms.course.infrastructure.persistence.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaCourseRepository extends JpaRepository<CourseEntity, Long> {
}

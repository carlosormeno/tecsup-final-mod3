package com.tecsup.lms.enrollment.domain.port;

// Puerto para validar que un curso existe y está publicado en course-service
public interface CourseValidationPort {

    boolean existsAndIsPublished(Long courseId);
}

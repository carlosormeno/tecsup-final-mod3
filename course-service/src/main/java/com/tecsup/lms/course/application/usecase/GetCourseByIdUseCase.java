package com.tecsup.lms.course.application.usecase;

import com.tecsup.lms.course.domain.exception.CourseNotFoundException;
import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Caso de uso: Obtener courseo por ID
 */
@RequiredArgsConstructor
@Slf4j
public class GetCourseByIdUseCase {
    
    private final CourseRepository courseRepository;
    
    public Course execute(Long id) {
        log.debug("Executing GetCourseByIdUseCase for id: {}", id);
        return courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
    }
}

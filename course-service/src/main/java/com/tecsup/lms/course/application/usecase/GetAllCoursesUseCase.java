package com.tecsup.lms.course.application.usecase;

import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * Caso de uso: Obtener todos los courseos
 */
@RequiredArgsConstructor
@Slf4j
public class GetAllCoursesUseCase {
    
    private final CourseRepository courseRepository;
    
    public List<Course> execute() {
        log.debug("Executing GetAllCoursesUseCase");
        return courseRepository.findAll();
    }
}

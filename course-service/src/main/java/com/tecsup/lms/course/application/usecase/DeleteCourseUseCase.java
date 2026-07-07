package com.tecsup.lms.course.application.usecase;

import com.tecsup.lms.course.domain.exception.CourseNotFoundException;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Caso de uso: Eliminar un courseo
 */
@RequiredArgsConstructor
@Slf4j
public class DeleteCourseUseCase {
    
    private final CourseRepository courseRepository;
    
    public void execute(Long id) {
        log.debug("Executing DeleteCourseUseCase for id: {}", id);
        
        // Verificar que el courseo existe
        if (!courseRepository.existsById(id)) {
            throw new CourseNotFoundException(id);
        }
        
        // Eliminar courseo
        courseRepository.deleteById(id);
        log.info("Course deleted successfully with id: {}", id);
    }
}

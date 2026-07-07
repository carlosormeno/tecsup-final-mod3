package com.tecsup.lms.course.domain.exception;

/**
 * Excepción cuando no se encuentra un courseo
 */
public class CourseNotFoundException extends RuntimeException {
    
    public CourseNotFoundException(String message) {
        super(message);
    }
    
    public CourseNotFoundException(Long id) {
        super("Course not found with id: " + id);
    }
}

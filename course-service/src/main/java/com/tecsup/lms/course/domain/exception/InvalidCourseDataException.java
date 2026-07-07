package com.tecsup.lms.course.domain.exception;

/**
 * Excepción cuando los datos del courseo son inválidos
 */
public class InvalidCourseDataException extends RuntimeException {
    
    public InvalidCourseDataException(String message) {
        super(message);
    }
}

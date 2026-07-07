package com.tecsup.lms.enrollment.domain.port;

// Puerto para validar que un usuario existe en user-service
public interface UserValidationPort {

    boolean existsById(Long userId);
}

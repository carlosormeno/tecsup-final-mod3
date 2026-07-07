package com.tecsup.lms.user.application.usecase;

import com.tecsup.lms.user.domain.model.User;
import com.tecsup.lms.user.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * Caso de uso: Obtener todos los usuarios
 */
@RequiredArgsConstructor
@Slf4j
public class GetAllUsersUseCase {
    
    private final UserRepository userRepository;
    
    public List<User> execute() {
        log.debug("Executing GetAllUsersUseCase");
        return userRepository.findAll();
    }
}

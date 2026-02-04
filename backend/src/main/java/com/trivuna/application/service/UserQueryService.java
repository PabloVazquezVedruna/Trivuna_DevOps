package com.trivuna.application.service;

import com.trivuna.domain.exception.UserNotFoundException;
import com.trivuna.domain.model.User;
import com.trivuna.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de las operaciones de consulta de los usuarios.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserQueryService {

    private final UserRepositoryPort userRepository;

    /**
     * Obtiene el usuario actual por su ID.
     */
    public User getCurrentUser(Long userId) {
        log.debug("Fetching current user with id: {}", userId);
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }

    /**
     * Obtiene un usuario específico por su ID único.
     */
    public User getUserById(Long id) {
        log.debug("Fetching user by id: {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    /**
     * Obtiene un usuario por su dirección de correo electrónico.
     */
    public User getUserByEmail(String email) {
        log.debug("Fetching user by email: {}", email);
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));
    }
}

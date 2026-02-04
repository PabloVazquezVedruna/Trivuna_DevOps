package com.trivuna.application.service;

import com.trivuna.application.dto.RegisterUserCommand;
import com.trivuna.application.dto.LoginUserCommand;
import com.trivuna.application.dto.UpdateUserCommand;
import com.trivuna.domain.exception.InvalidCredentialsException;
import com.trivuna.domain.exception.UserAlreadyExistsException;
import com.trivuna.domain.exception.UserNotFoundException;
import com.trivuna.domain.exception.CourseNotFoundException;
import com.trivuna.domain.model.Course;
import com.trivuna.domain.model.Role;
import com.trivuna.domain.model.User;
import com.trivuna.domain.port.out.CourseRepositoryPort;
import com.trivuna.domain.port.out.RoleRepositoryPort;
import com.trivuna.domain.port.out.UserRepositoryPort;
import com.trivuna.infrastructure.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Servicio encargado de las operaciones de escritura (comandos) de los
 * usuarios.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserCommandService {

    private final UserRepositoryPort userRepository;
    private final RoleRepositoryPort roleRepository;
    private final CourseRepositoryPort courseRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    /**
     * Registra un nuevo usuario en el sistema.
     * Realiza validaciones de email y username único.
     */
    @Transactional
    public User register(RegisterUserCommand command) {
        log.info("Registering user with email: {}", command.getEmail());

        if (userRepository.existsByEmail(command.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered: " + command.getEmail());
        }

        if (userRepository.existsByUsername(command.getUsername())) {
            throw new UserAlreadyExistsException("Username already taken: " + command.getUsername());
        }

        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Default role USER not found"));

        Course course = courseRepository.findById(command.getCourseId())
                .orElseThrow(() -> new CourseNotFoundException(command.getCourseId()));

        User user = User.builder()
                .email(command.getEmail())
                .password(passwordEncoder.encode(command.getPassword()))
                .username(command.getUsername())
                .avatarUrl(command.getAvatarUrl() != null ? command.getAvatarUrl()
                        : "https://randomuser.me/api/portraits/lego/2.jpg")
                .name(command.getName())
                .surname1(command.getSurname1())
                .surname2(command.getSurname2())
                .createDate(LocalDateTime.now())
                .score(0)
                .role(userRole)
                .course(course)
                .build();

        User savedUser = userRepository.save(user);
        log.info("User registered successfully with id: {}", savedUser.getId());

        return savedUser;
    }

    /**
     * Autentica a un usuario y genera un token JWT si las credenciales son válidas.
     */
    public String login(LoginUserCommand command) {
        log.info("Login attempt for email: {}", command.getEmail());

        User user = userRepository.findByEmail(command.getEmail())
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(command.getPassword(), user.getPassword())) {
            log.warn("Invalid password for email: {}", command.getEmail());
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(user);
        log.info("Login successful for user id: {}", user.getId());

        return token;
    }

    /**
     * Actualiza la información del perfil de un usuario.
     */
    @Transactional
    public User updateUser(Long userId, UpdateUserCommand command) {
        log.info("Updating user with id: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        if (command.getAvatarUrl() != null) {
            user.setAvatarUrl(command.getAvatarUrl());
        }
        if (command.getName() != null) {
            user.setName(command.getName());
        }
        if (command.getSurname1() != null) {
            user.setSurname1(command.getSurname1());
        }
        if (command.getSurname2() != null) {
            user.setSurname2(command.getSurname2());
        }

        User updatedUser = userRepository.save(user);
        log.info("User updated successfully: {}", userId);

        return updatedUser;
    }
}

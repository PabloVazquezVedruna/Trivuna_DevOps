package com.trivuna.application.service;

import com.trivuna.application.dto.LoginUserCommand;
import com.trivuna.application.dto.RegisterUserCommand;
import com.trivuna.application.dto.UpdateUserCommand;
import com.trivuna.domain.port.out.CourseRepositoryPort;
import com.trivuna.domain.port.out.RoleRepositoryPort;
import com.trivuna.domain.port.out.UserRepositoryPort;
import com.trivuna.domain.model.Course;
import com.trivuna.domain.model.Role;
import com.trivuna.domain.model.User;
import com.trivuna.infrastructure.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserCommandServiceTest {

    @Mock
    private UserRepositoryPort userRepository;
    @Mock
    private RoleRepositoryPort roleRepository;
    @Mock
    private CourseRepositoryPort courseRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtService jwtService;
    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private UserCommandService userCommandService;

    @Test
    void register_NewUser_ShouldReturnUser() {
        // Arrange
        RegisterUserCommand command = new RegisterUserCommand();
        command.setEmail("test@test.com");
        command.setPassword("password");
        command.setUsername("user");
        command.setCourseId(1L);

        Role role = Role.builder().name("USER").build();
        Course course = Course.builder().id(1L).name("Course").build();
        User savedUser = User.builder().id(1L).email(command.getEmail()).role(role).course(course).build();

        when(userRepository.existsByEmail(command.getEmail())).thenReturn(false);
        when(userRepository.existsByUsername(command.getUsername())).thenReturn(false);
        when(roleRepository.findByName("USER")).thenReturn(Optional.of(role));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(passwordEncoder.encode(command.getPassword())).thenReturn("encodedPass");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // Act
        User result = userCommandService.register(command);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void login_ValidCredentials_ShouldReturnToken() {
        // Arrange
        LoginUserCommand command = new LoginUserCommand();
        command.setEmail("test@test.com");
        command.setPassword("password");

        User user = User.builder().email("test@test.com").password("encodedPass").build();

        when(userRepository.findByEmail(command.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password", "encodedPass")).thenReturn(true);
        when(jwtService.generateToken(user)).thenReturn("jwt-token");

        // Act
        String token = userCommandService.login(command);

        // Assert
        assertEquals("jwt-token", token);
    }

    @Test
    void register_ExistingEmail_ShouldThrowException() {
        RegisterUserCommand command = new RegisterUserCommand();
        command.setEmail("exists@test.com");
        when(userRepository.existsByEmail("exists@test.com")).thenReturn(true);
        assertThrows(RuntimeException.class, () -> userCommandService.register(command));
    }

    @Test
    void updateProfile_ValidRequest_ShouldReturnUpdatedUser() {
        UpdateUserCommand command = new UpdateUserCommand();
        command.setName("New Name");
        command.setSurname1("New Surname");

        User user = User.builder().id(1L).email("test@test.com").build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        User result = userCommandService.updateUser(1L, command);

        assertNotNull(result);
        assertEquals("New Name", result.getName());
        assertEquals("New Surname", result.getSurname1());
    }
}

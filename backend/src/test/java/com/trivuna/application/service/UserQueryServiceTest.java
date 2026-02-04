package com.trivuna.application.service;

import com.trivuna.domain.model.User;
import com.trivuna.domain.port.out.UserRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserQueryServiceTest {

    @Mock
    private UserRepositoryPort userRepository;

    @InjectMocks
    private UserQueryService userQueryService;

    @Test
    void getUserByEmail_ShouldReturnUser() {
        // Arrange
        User user = User.builder().id(1L).email("test@test.com").build();
        when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));

        // Act
        User result = userQueryService.getUserByEmail("test@test.com");

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
}

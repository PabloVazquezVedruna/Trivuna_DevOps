package com.trivuna.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.trivuna.api.dto.response.AuthResponse;
import com.trivuna.api.dto.response.UserResponse;
import com.trivuna.api.mapper.ResponseMapper;
import com.trivuna.application.dto.LoginUserCommand;
import com.trivuna.application.dto.RegisterUserCommand;
import com.trivuna.application.service.UserCommandService;
import com.trivuna.application.service.UserQueryService;
import com.trivuna.domain.model.User;
import com.trivuna.infrastructure.security.JwtAuthenticationFilter;
import com.trivuna.infrastructure.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserCommandService userCommandService;

    @MockBean
    private UserQueryService userQueryService;

    @MockBean
    private ResponseMapper responseMapper;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    void register_ValidRequest_ShouldReturnCreated() throws Exception {
        RegisterUserCommand command = new RegisterUserCommand();
        command.setUsername("testuser");
        command.setEmail("test@test.com");
        command.setPassword("password");
        command.setName("Test");
        command.setCourseId(1L);

        User user = User.builder().id(1L).username("testuser").build();
        UserResponse userResponse = new UserResponse();
        userResponse.setId(1L);
        userResponse.setUsername("testuser");

        when(userCommandService.register(any(RegisterUserCommand.class))).thenReturn(user);
        when(responseMapper.toResponse(user)).thenReturn(userResponse);

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(command)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("testuser"));
    }

    @Test
    void login_ValidRequest_ShouldReturnOk() throws Exception {
        LoginUserCommand command = new LoginUserCommand();
        command.setEmail("test@test.com");
        command.setPassword("password");

        User user = User.builder().id(1L).email("test@test.com").build();
        UserResponse userResponse = new UserResponse();
        userResponse.setId(1L);

        when(userCommandService.login(any(LoginUserCommand.class))).thenReturn("jwt-token");
        when(userQueryService.getUserByEmail(anyString())).thenReturn(user);
        when(responseMapper.toResponse(user)).thenReturn(userResponse);

        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(command)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("jwt-token"));
    }
}

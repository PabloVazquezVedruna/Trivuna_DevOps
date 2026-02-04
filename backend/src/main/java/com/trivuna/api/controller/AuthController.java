package com.trivuna.api.controller;

import com.trivuna.api.dto.response.AuthResponse;
import com.trivuna.api.dto.response.UserResponse;
import com.trivuna.api.mapper.ResponseMapper;
import com.trivuna.application.dto.LoginUserCommand;
import com.trivuna.application.dto.RegisterUserCommand;
import com.trivuna.application.service.UserCommandService;
import com.trivuna.application.service.UserQueryService;
import com.trivuna.domain.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para la autenticación de usuarios.
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Endpoints públicos para la autenticación de usuarios")
public class AuthController {

    private final UserCommandService userCommandService;
    private final UserQueryService userQueryService;
    private final ResponseMapper mapper;

    /**
     * Registra un nuevo usuario en la plataforma.
     */
    @PostMapping("/register")
    @Operation(summary = "Registrar un nuevo usuario", description = "Crea una nueva cuenta de usuario")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserCommand command) {
        log.info("Register request for email: {}", command.getEmail());
        User user = userCommandService.register(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(user));
    }

    /**
     * Autentica a un usuario y devuelve un token JWT.
     */
    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Autentica al usuario y devuelve un token JWT")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginUserCommand command) {
        log.info("Login request for email: {}", command.getEmail());
        String token = userCommandService.login(command);
        User user = userQueryService.getUserByEmail(command.getEmail());
        return ResponseEntity.ok(AuthResponse.of(token, mapper.toResponse(user)));
    }

    /**
     * Obtiene la información del usuario autenticado actualmente.
     */
    @GetMapping("/me")
    @Operation(summary = "Obtener usuario actual", description = "Devuelve la información del usuario autenticado")
    public ResponseEntity<UserResponse> me(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        log.info("Me request for user id: {}", userId);
        User user = userQueryService.getCurrentUser(userId);
        return ResponseEntity.ok(mapper.toResponse(user));
    }
}

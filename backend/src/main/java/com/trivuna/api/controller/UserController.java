package com.trivuna.api.controller;

import com.trivuna.api.dto.response.UserResponse;
import com.trivuna.api.mapper.ResponseMapper;
import com.trivuna.application.dto.UpdateUserCommand;
import com.trivuna.application.service.UserCommandService;
import com.trivuna.application.service.UserQueryService;
import com.trivuna.domain.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para la gestión de información de usuarios.
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Endpoints privados para la gestión de usuarios")
@SecurityRequirement(name = "Bearer Authentication")
public class UserController {

    private final UserCommandService userCommandService;
    private final UserQueryService userQueryService;
    private final ResponseMapper mapper;

    /**
     * Actualiza el perfil del usuario autenticado actualmente.
     */
    @PutMapping("/me")
    @Operation(summary = "Actualizar mi perfil", description = "Actualiza el perfil del usuario autenticado")
    public ResponseEntity<UserResponse> updateMe(
            Authentication authentication,
            @RequestBody UpdateUserCommand command) {
        Long userId = (Long) authentication.getPrincipal();
        log.info("Update user request for id: {}", userId);
        User user = userCommandService.updateUser(userId, command);
        return ResponseEntity.ok(mapper.toResponse(user));
    }

    /**
     * Obtiene la información de un usuario específico por su ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener usuario por ID", description = "Devuelve un usuario por su ID único")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        log.info("Get user request for id: {}", id);
        User user = userQueryService.getUserById(id);
        return ResponseEntity.ok(mapper.toResponse(user));
    }
}

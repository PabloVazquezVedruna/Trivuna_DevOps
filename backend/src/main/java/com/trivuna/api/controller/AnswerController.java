package com.trivuna.api.controller;

import com.trivuna.api.dto.response.AnswerResponse;
import com.trivuna.api.mapper.ResponseMapper;
import com.trivuna.application.dto.SubmitAnswerCommand;
import com.trivuna.application.service.AnswerCommandService;
import com.trivuna.application.service.AnswerQueryService;
import com.trivuna.domain.model.Answer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para la gestión de respuestas de los usuarios.
 */
@Slf4j
@RestController
@RequestMapping("/api/answers")
@RequiredArgsConstructor
@Tag(name = "Respuestas", description = "Endpoints privados para la gestión de respuestas")
@SecurityRequirement(name = "Bearer Authentication")
public class AnswerController {

    private final AnswerCommandService answerCommandService;
    private final AnswerQueryService answerQueryService;
    private final ResponseMapper mapper;

    /**
     * Envía una respuesta a una pregunta.
     * Incrementa la puntuación del usuario y del curso si es correcta.
     */
    @PostMapping
    @Operation(summary = "Enviar una respuesta", description = "Envía una respuesta para una pregunta específica. Incrementa las puntuaciones del usuario y del curso.")
    public ResponseEntity<AnswerResponse> submitAnswer(
            Authentication authentication,
            @Valid @RequestBody SubmitAnswerCommand command) {
        Long userId = (Long) authentication.getPrincipal();
        log.info("User {} submitting answer for question {}", userId, command.getQuestionId());
        Answer answer = answerCommandService.submitAnswer(userId, command);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(answer));
    }

    /**
     * Obtiene todas las respuestas de forma paginada.
     * Puede filtrarse por el ID del usuario.
     */
    @GetMapping
    @Operation(summary = "Obtener todas las respuestas", description = "Devuelve todas las respuestas con paginación. Puede filtrarse por userId.")
    public ResponseEntity<Page<AnswerResponse>> getAllAnswers(
            @RequestParam(required = false) Long userId,
            @PageableDefault(size = 10) Pageable pageable) {
        log.info("Get answers request. userId: {}, pageable: {}", userId, pageable);

        Page<Answer> answers;
        if (userId != null) {
            answers = answerQueryService.getAnswersByUser(userId, pageable);
        } else {
            answers = answerQueryService.getAllAnswers(pageable);
        }

        return ResponseEntity.ok(answers.map(mapper::toResponse));
    }
}

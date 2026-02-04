package com.trivuna.api.controller;

import com.trivuna.api.dto.response.QuestionResponse;
import com.trivuna.api.mapper.ResponseMapper;
import com.trivuna.application.dto.CreateQuestionsCommand;
import com.trivuna.application.service.QuestionCommandService;
import com.trivuna.application.service.QuestionQueryService;
import com.trivuna.domain.model.Question;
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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador para la gestión de preguntas del juego.
 */
@Slf4j
@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
@Tag(name = "Preguntas", description = "Endpoints para la gestión de preguntas")
@SecurityRequirement(name = "Bearer Authentication")
public class QuestionController {

    private final QuestionCommandService questionCommandService;
    private final QuestionQueryService questionQueryService;
    private final ResponseMapper mapper;

    /**
     * Crea múltiples preguntas en el sistema (Solo Administrador).
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Crear preguntas", description = "Crea múltiples preguntas (Solo ADMIN)")
    public ResponseEntity<List<QuestionResponse>> createQuestions(
            Authentication authentication,
            @Valid @RequestBody CreateQuestionsCommand command) {
        Long adminId = (Long) authentication.getPrincipal();
        log.info("Admin {} creating {} questions", adminId, command.getQuestions().size());
        List<Question> questions = questionCommandService.createQuestions(command, adminId);
        List<QuestionResponse> response = questions.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Obtiene todas las preguntas registradas con paginación.
     */
    @GetMapping
    @Operation(summary = "Obtener todas las preguntas", description = "Devuelve todas las preguntas con paginación")
    public ResponseEntity<Page<QuestionResponse>> getAllQuestions(
            @PageableDefault(size = 10) Pageable pageable) {
        log.info("Get all questions with pageable: {}", pageable);
        Page<Question> questions = questionQueryService.getAllQuestions(pageable);
        return ResponseEntity.ok(questions.map(mapper::toResponse));
    }

    /**
     * Obtiene las preguntas de una categoría específica con paginación.
     */
    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Obtener preguntas por categoría", description = "Devuelve las preguntas de una categoría específica con paginación")
    public ResponseEntity<Page<QuestionResponse>> getQuestionsByCategory(
            @PathVariable Long categoryId,
            @PageableDefault(size = 10) Pageable pageable) {
        log.info("Get questions by category: {} with pageable: {}", categoryId, pageable);
        Page<Question> questions = questionQueryService.getQuestionsByCategory(categoryId, pageable);
        return ResponseEntity.ok(questions.map(mapper::toResponse));
    }

    /**
     * Obtiene las preguntas no respondidas de una categoría para el usuario
     * autenticado.
     */
    @GetMapping("/category/{categoryId}/unanswered")
    @Operation(summary = "Obtener preguntas no respondidas por categoría", description = "Devuelve las preguntas de una categoría que el usuario autenticado aún no ha respondido")
    public ResponseEntity<Page<QuestionResponse>> getUnansweredQuestions(
            Authentication authentication,
            @PathVariable Long categoryId,
            @PageableDefault(size = 10) Pageable pageable) {
        Long userId = (Long) authentication.getPrincipal();
        log.info("Get unanswered questions for user: {} category: {}", userId, categoryId);
        Page<Question> questions = questionQueryService.getUnansweredQuestionsByCategory(userId, categoryId, pageable);
        return ResponseEntity.ok(questions.map(mapper::toResponse));
    }

    /**
     * Obtiene una pregunta específica por su ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener pregunta por ID", description = "Devuelve una pregunta por su ID único")
    public ResponseEntity<QuestionResponse> getQuestionById(@PathVariable Long id) {
        log.info("Get question by id: {}", id);
        Question question = questionQueryService.getQuestionById(id);
        return ResponseEntity.ok(mapper.toResponse(question));
    }
}

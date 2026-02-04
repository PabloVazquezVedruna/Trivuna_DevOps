package com.trivuna.application.service;

import com.trivuna.domain.exception.QuestionNotFoundException;
import com.trivuna.domain.model.Question;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de las operaciones de consulta de las preguntas.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class QuestionQueryService {

    private final QuestionRepositoryPort questionRepository;

    /**
     * Obtiene todas las preguntas registradas con paginación.
     */
    public Page<Question> getAllQuestions(Pageable pageable) {
        log.debug("Fetching all questions with pagination: {}", pageable);
        return questionRepository.findAll(pageable);
    }

    /**
     * Obtiene las preguntas de una categoría específica con paginación.
     */
    public Page<Question> getQuestionsByCategory(Long categoryId, Pageable pageable) {
        log.debug("Fetching questions by category: {} with pagination: {}", categoryId, pageable);
        return questionRepository.findByCategoryId(categoryId, pageable);
    }

    /**
     * Obtiene preguntas no respondidas para un usuario en una categoría específica.
     */
    public Page<Question> getUnansweredQuestionsByCategory(Long userId, Long categoryId, Pageable pageable) {
        log.debug("Fetching unanswered questions for user: {} category: {}", userId, categoryId);
        return questionRepository.findUnansweredByUserAndCategory(userId, categoryId, pageable);
    }

    /**
     * Obtiene una pregunta específica por su ID.
     */
    public Question getQuestionById(Long id) {
        log.debug("Fetching question by id: {}", id);
        return questionRepository.findById(id)
                .orElseThrow(() -> new QuestionNotFoundException(id));
    }
}

package com.trivuna.application.service;

import com.trivuna.domain.model.Answer;
import com.trivuna.domain.port.out.AnswerRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de las operaciones de consulta de las respuestas.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnswerQueryService {

    private final AnswerRepositoryPort answerRepository;

    /**
     * Obtiene todas las respuestas registradas con paginación.
     */
    public Page<Answer> getAllAnswers(Pageable pageable) {
        log.debug("Fetching all answers with pagination: {}", pageable);
        return answerRepository.findAll(pageable);
    }

    /**
     * Obtiene todas las respuestas de un usuario específico con paginación.
     */
    public Page<Answer> getAnswersByUser(Long userId, Pageable pageable) {
        log.debug("Fetching answers for user: {} with pagination: {}", userId, pageable);
        return answerRepository.findByUserId(userId, pageable);
    }
}

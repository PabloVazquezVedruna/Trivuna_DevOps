package com.trivuna.application.service;

import com.trivuna.application.dto.SubmitAnswerCommand;
import com.trivuna.domain.exception.AlreadyAnsweredException;
import com.trivuna.domain.exception.QuestionNotFoundException;
import com.trivuna.domain.exception.UserNotFoundException;
import com.trivuna.domain.model.Answer;
import com.trivuna.domain.model.Question;
import com.trivuna.domain.model.User;
import com.trivuna.domain.port.out.AnswerRepositoryPort;
import com.trivuna.domain.port.out.CourseRepositoryPort;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import com.trivuna.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Servicio encargado de las operaciones de escritura (comandos) de las
 * respuestas.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AnswerCommandService {

    private final AnswerRepositoryPort answerRepository;
    private final QuestionRepositoryPort questionRepository;
    private final UserRepositoryPort userRepository;
    private final CourseRepositoryPort courseRepository;

    /**
     * Envía una respuesta a una pregunta.
     * Esta es una operación transaccional que:
     * 1. Inserta la respuesta.
     * 2. Incrementa la puntuación del usuario en 1 (si es correcta).
     * 3. Incrementa la puntuación del curso en 1 (si es correcta).
     */
    @Transactional
    public Answer submitAnswer(Long userId, SubmitAnswerCommand command) {
        log.info("User {} submitting answer for question {}", userId, command.getQuestionId());

        // Verify user exists
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        // Verify question exists
        if (questionRepository.findById(command.getQuestionId()).isEmpty()) {
            throw new QuestionNotFoundException(command.getQuestionId());
        }

        // Check if already answered
        if (answerRepository.existsByUserIdAndQuestionId(userId, command.getQuestionId())) {
            log.warn("User {} has already answered question {}", userId, command.getQuestionId());
            throw new AlreadyAnsweredException(command.getQuestionId());
        }

        // 0. Verify question and answer correctness
        Question question = questionRepository.findById(command.getQuestionId())
                .orElseThrow(() -> new QuestionNotFoundException(command.getQuestionId()));
        boolean isCorrect = command.getSelectedAnswer().equals(question.getCorrectAnswer());

        // 1. Insert the answer
        Answer answer = Answer.builder()
                .userId(userId)
                .questionId(command.getQuestionId())
                .selectedAnswer(command.getSelectedAnswer())
                .isCorrect(isCorrect)
                .createDate(LocalDateTime.now())
                .build();

        Answer savedAnswer = answerRepository.save(answer);
        log.debug("Answer saved for user {} question {}", userId, command.getQuestionId());

        if (isCorrect) {
            userRepository.incrementScore(userId);
            log.debug("User {} score incremented", userId);

            // 3. Increment course score
            Long courseId = user.getCourse().getId();
            courseRepository.incrementScore(courseId);
            log.debug("Course {} score incremented", courseId);
        }

        log.info("Answer submitted successfully for user {} question {}", userId, command.getQuestionId());

        return savedAnswer;
    }
}

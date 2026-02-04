package com.trivuna.application.service;

import com.trivuna.application.dto.CreateQuestionCommand;
import com.trivuna.application.dto.CreateQuestionsCommand;
import com.trivuna.domain.exception.CategoryNotFoundException;
import com.trivuna.domain.model.Category;
import com.trivuna.domain.model.Question;
import com.trivuna.domain.model.User;
import com.trivuna.domain.port.out.CategoryRepositoryPort;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import com.trivuna.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio encargado de las operaciones de escritura (comandos) de las
 * preguntas.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class QuestionCommandService {

        private final QuestionRepositoryPort questionRepository;
        private final CategoryRepositoryPort categoryRepository;
        private final UserRepositoryPort userRepository;

        /**
         * Crea múltiples preguntas en el sistema.
         * 
         * @param command     Contenedor con la lista de preguntas a crear.
         * @param adminUserId ID del administrador que realiza la acción.
         * @return Lista de preguntas creadas.
         */
        @Transactional
        public List<Question> createQuestions(CreateQuestionsCommand command, Long adminUserId) {
                log.info("Creating {} questions by admin user: {}", command.getQuestions().size(), adminUserId);

                User admin = userRepository.findById(adminUserId)
                                .orElseThrow(() -> new RuntimeException("Admin user not found"));

                List<Question> questions = command.getQuestions().stream()
                                .map(cmd -> createQuestionFromCommand(cmd, admin))
                                .collect(Collectors.toList());

                List<Question> savedQuestions = questionRepository.saveAll(questions);
                log.info("Created {} questions successfully", savedQuestions.size());

                return savedQuestions;
        }

        private Question createQuestionFromCommand(CreateQuestionCommand cmd, User createdBy) {
                Category category = categoryRepository.findById(cmd.getCategoryId())
                                .orElseThrow(() -> new CategoryNotFoundException(cmd.getCategoryId()));

                return Question.builder()
                                .questionText(cmd.getQuestionText())
                                .incorrectAnswer1(cmd.getIncorrectAnswer1())
                                .incorrectAnswer2(cmd.getIncorrectAnswer2())
                                .incorrectAnswer3(cmd.getIncorrectAnswer3())
                                .correctAnswer(cmd.getCorrectAnswer())
                                .isApproved(true)
                                .category(category)
                                .createdBy(createdBy)
                                .build();
        }
}

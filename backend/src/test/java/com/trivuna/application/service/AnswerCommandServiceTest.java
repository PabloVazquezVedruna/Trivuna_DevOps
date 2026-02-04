package com.trivuna.application.service;

import com.trivuna.application.dto.SubmitAnswerCommand;
import com.trivuna.domain.port.out.AnswerRepositoryPort;
import com.trivuna.domain.port.out.CourseRepositoryPort;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import com.trivuna.domain.port.out.UserRepositoryPort;
import com.trivuna.domain.model.Answer;
import com.trivuna.domain.model.Course;
import com.trivuna.domain.model.Question;
import com.trivuna.domain.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AnswerCommandServiceTest {

    @Mock
    private AnswerRepositoryPort answerRepository;

    @Mock
    private QuestionRepositoryPort questionRepository;

    @Mock
    private UserRepositoryPort userRepository;

    @Mock
    private CourseRepositoryPort courseRepository;

    @InjectMocks
    private AnswerCommandService answerCommandService;

    private User user;
    private Question question;
    private Course course;

    @BeforeEach
    void setUp() {
        course = Course.builder()
                .id(1L)
                .name("DAW")
                .score(0)
                .build();

        user = User.builder()
                .id(1L)
                .username("student")
                .score(0)
                .course(course)
                .build();

        question = Question.builder()
                .id(100L)
                .questionText("What is 2+2?")
                .correctAnswer("4")
                .build();
    }

    @Test
    void submitAnswerCorrectAnswerShouldIncrementScores() {
        // Arrange
        SubmitAnswerCommand command = new SubmitAnswerCommand();
        command.setQuestionId(100L);
        command.setSelectedAnswer("4");

        when(questionRepository.findById(100L)).thenReturn(Optional.of(question));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        when(answerRepository.save(any(Answer.class))).thenAnswer(invocation -> {
            Answer a = invocation.getArgument(0);
            a.setId(123L);
            return a;
        });

        // Act
        Answer result = answerCommandService.submitAnswer(1L, command);

        // Assert
        assertNotNull(result);
        assertEquals("4", result.getSelectedAnswer());

        verify(userRepository).incrementScore(1L);
        verify(courseRepository).incrementScore(1L);
        verify(answerRepository).save(any(Answer.class));
    }

    @Test
    void submitAnswerIncorrectAnswerShouldNotIncrementScores() {
        // Arrange
        SubmitAnswerCommand command = new SubmitAnswerCommand();
        command.setQuestionId(100L);
        command.setSelectedAnswer("5"); // Incorrect

        when(questionRepository.findById(100L)).thenReturn(Optional.of(question));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(answerRepository.save(any(Answer.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        answerCommandService.submitAnswer(1L, command);

        // Assert
        verify(userRepository, never()).incrementScore(anyLong());
        verify(courseRepository, never()).incrementScore(anyLong());
        verify(answerRepository).save(any(Answer.class));
    }
}

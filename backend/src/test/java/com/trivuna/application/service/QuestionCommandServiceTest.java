package com.trivuna.application.service;

import com.trivuna.application.dto.CreateQuestionCommand;
import com.trivuna.application.dto.CreateQuestionsCommand;
import com.trivuna.domain.model.Category;
import com.trivuna.domain.model.Question;
import com.trivuna.domain.model.User;
import com.trivuna.domain.port.out.CategoryRepositoryPort;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import com.trivuna.domain.port.out.UserRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuestionCommandServiceTest {

    @Mock
    private QuestionRepositoryPort questionRepository;

    @Mock
    private CategoryRepositoryPort categoryRepository;

    @Mock
    private UserRepositoryPort userRepository;

    @InjectMocks
    private QuestionCommandService questionCommandService;

    @Test
    void createQuestions_ValidRequest_ShouldSaveAll() {
        // Arrange
        CreateQuestionCommand q1 = new CreateQuestionCommand();
        q1.setQuestionText("Q1");
        q1.setCorrectAnswer("A");
        q1.setIncorrectAnswer1("B");
        q1.setIncorrectAnswer2("C");
        q1.setIncorrectAnswer3("D");
        q1.setCategoryId(1L);

        CreateQuestionsCommand command = new CreateQuestionsCommand();
        command.setQuestions(List.of(q1));

        User admin = User.builder().id(99L).build();
        Category category = Category.builder().id(1L).name("Tech").build();

        when(userRepository.findById(99L)).thenReturn(Optional.of(admin));
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(questionRepository.saveAll(anyList())).thenAnswer(i -> i.getArgument(0));

        // Act
        List<Question> result = questionCommandService.createQuestions(command, 99L);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Q1", result.get(0).getQuestionText());
        verify(questionRepository).saveAll(anyList());
    }
}

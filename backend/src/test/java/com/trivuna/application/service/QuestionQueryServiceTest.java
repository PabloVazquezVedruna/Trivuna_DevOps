package com.trivuna.application.service;

import com.trivuna.domain.model.Question;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class QuestionQueryServiceTest {

    @Mock
    private QuestionRepositoryPort questionRepository;

    @InjectMocks
    private QuestionQueryService questionQueryService;

    @Test
    void getAllQuestions_ShouldReturnPaginatedResults() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Question q = Question.builder().id(1L).questionText("Test").build();
        Page<Question> page = new PageImpl<>(List.of(q));

        when(questionRepository.findAll(pageable)).thenReturn(page);

        // Act
        Page<Question> result = questionQueryService.getAllQuestions(pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
        assertEquals("Test", result.getContent().get(0).getQuestionText());
    }
}

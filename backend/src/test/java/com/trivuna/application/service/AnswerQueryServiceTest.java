package com.trivuna.application.service;

import com.trivuna.domain.exception.QuestionNotFoundException;
import com.trivuna.domain.model.Answer;
import com.trivuna.domain.port.out.AnswerRepositoryPort;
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnswerQueryServiceTest {

    @Mock
    private AnswerRepositoryPort answerRepository;

    @InjectMocks
    private AnswerQueryService answerQueryService;

    @Test
    void getAllAnswers_ShouldReturnPaginatedResults() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Answer a = Answer.builder().id(1L).build();
        Page<Answer> page = new PageImpl<>(List.of(a));

        when(answerRepository.findAll(pageable)).thenReturn(page);

        // Act
        Page<Answer> result = answerQueryService.getAllAnswers(pageable);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void getAnswersByUser_ShouldReturnResults() {
        Pageable pageable = PageRequest.of(0, 10);
        when(answerRepository.findByUserId(1L, pageable)).thenReturn(Page.empty());
        Page<Answer> result = answerQueryService.getAnswersByUser(1L, pageable);
        assertNotNull(result);
    }
}

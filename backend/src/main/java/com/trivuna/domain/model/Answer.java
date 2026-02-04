package com.trivuna.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Answer {
    private Long id;
    private Long userId;
    private Long questionId;
    private LocalDateTime createDate;
    private String selectedAnswer;
    private Boolean isCorrect;
}

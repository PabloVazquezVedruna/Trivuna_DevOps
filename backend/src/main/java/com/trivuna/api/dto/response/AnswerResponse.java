package com.trivuna.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnswerResponse {
    private Long id;
    private Long userId;
    private Long questionId;
    private String selectedAnswer;
    private Boolean isCorrect;
    private LocalDateTime createDate;
}

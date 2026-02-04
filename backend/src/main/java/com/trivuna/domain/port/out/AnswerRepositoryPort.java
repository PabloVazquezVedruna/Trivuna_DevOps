package com.trivuna.domain.port.out;

import com.trivuna.domain.model.Answer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface AnswerRepositoryPort {
    Answer save(Answer answer);

    Optional<Answer> findByUserIdAndQuestionId(Long userId, Long questionId);

    boolean existsByUserIdAndQuestionId(Long userId, Long questionId);

    Page<Answer> findAll(Pageable pageable);

    Page<Answer> findByUserId(Long userId, Pageable pageable);
}

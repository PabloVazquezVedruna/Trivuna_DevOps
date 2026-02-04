package com.trivuna.domain.port.out;

import com.trivuna.domain.model.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface QuestionRepositoryPort {
    Question save(Question question);

    List<Question> saveAll(List<Question> questions);

    Optional<Question> findById(Long id);

    Page<Question> findAll(Pageable pageable);

    Page<Question> findByCategoryId(Long categoryId, Pageable pageable);

    Page<Question> findUnansweredByUserAndCategory(Long userId, Long categoryId, Pageable pageable);
}

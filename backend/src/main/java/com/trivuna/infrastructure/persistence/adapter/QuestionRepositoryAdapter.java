package com.trivuna.infrastructure.persistence.adapter;

import com.trivuna.domain.model.Question;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import com.trivuna.infrastructure.persistence.entity.CategoryEntity;
import com.trivuna.infrastructure.persistence.entity.QuestionEntity;
import com.trivuna.infrastructure.persistence.entity.UserEntity;
import com.trivuna.infrastructure.persistence.mapper.EntityMapper;
import com.trivuna.infrastructure.persistence.repository.CategoryJpaRepository;
import com.trivuna.infrastructure.persistence.repository.QuestionJpaRepository;
import com.trivuna.infrastructure.persistence.repository.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class QuestionRepositoryAdapter implements QuestionRepositoryPort {

    private final QuestionJpaRepository jpaRepository;
    private final CategoryJpaRepository categoryRepository;
    private final UserJpaRepository userRepository;
    private final EntityMapper mapper;

    @Override
    public Question save(Question question) {
        CategoryEntity category = categoryRepository.findById(question.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        UserEntity user = userRepository.findById(question.getCreatedBy().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        QuestionEntity entity = mapper.toEntity(question, category, user);
        QuestionEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public List<Question> saveAll(List<Question> questions) {
        return questions.stream()
                .map(this::save)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Question> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Question> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Question> findByCategoryId(Long categoryId, Pageable pageable) {
        return jpaRepository.findByCategoryId(categoryId, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Question> findUnansweredByUserAndCategory(Long userId, Long categoryId, Pageable pageable) {
        return jpaRepository.findUnansweredByUserAndCategory(userId, categoryId, pageable)
                .map(mapper::toDomain);
    }
}

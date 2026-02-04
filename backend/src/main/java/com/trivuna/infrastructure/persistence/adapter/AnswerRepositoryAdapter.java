package com.trivuna.infrastructure.persistence.adapter;

import com.trivuna.domain.model.Answer;
import com.trivuna.domain.port.out.AnswerRepositoryPort;
import com.trivuna.infrastructure.persistence.entity.AnswerEntity;
import com.trivuna.infrastructure.persistence.mapper.EntityMapper;
import com.trivuna.infrastructure.persistence.repository.AnswerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AnswerRepositoryAdapter implements AnswerRepositoryPort {

    private final AnswerJpaRepository jpaRepository;
    private final EntityMapper mapper;

    @Override
    public Answer save(Answer answer) {
        AnswerEntity entity = mapper.toEntity(answer);
        AnswerEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Answer> findByUserIdAndQuestionId(Long userId, Long questionId) {
        return jpaRepository.findByUserIdAndQuestionId(userId, questionId)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByUserIdAndQuestionId(Long userId, Long questionId) {
        return jpaRepository.existsByUserIdAndQuestionId(userId, questionId);
    }

    @Override
    public Page<Answer> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Answer> findByUserId(Long userId, Pageable pageable) {
        return jpaRepository.findByUserId(userId, pageable).map(mapper::toDomain);
    }
}

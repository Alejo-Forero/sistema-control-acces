package com.uptc.login.infrastructure.adapter.out.persistence;

import com.uptc.login.domain.model.User;
import com.uptc.login.domain.port.out.UserRepository;
import com.uptc.login.infrastructure.adapter.out.persistence.entity.UserEntity;
import com.uptc.login.infrastructure.adapter.out.persistence.jpa.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository jpaRepository;

    @Override
    public User save(User user) {
        UserEntity entity = toEntity(user);
        UserEntity savedEntity = jpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<User> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId)
                .map(this::toDomain);
    }

    @Override
    public boolean existsByUserId(Long userId) {
        return jpaRepository.existsByUserId(userId);
    }

    private UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setUserId(user.getUserId());
        entity.setPassword(user.getPassword());
        entity.setLocked(user.isLocked());
        entity.setLockExpiration(user.getLockExpiration());
        entity.setFailedAttempts(user.getFailedAttempts());
        entity.setCreatedAt(user.getCreatedAt());
        entity.setUpdatedAt(user.getUpdatedAt());
        return entity;
    }

    private User toDomain(UserEntity entity) {
        return User.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .password(entity.getPassword())
                .locked(entity.isLocked())
                .lockExpiration(entity.getLockExpiration())
                .failedAttempts(entity.getFailedAttempts())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
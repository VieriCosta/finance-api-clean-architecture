package com.vieri.finance.infrastructure.repositoryimpl;

import com.vieri.finance.domain.model.User;
import com.vieri.finance.infrastructure.entity.UserEntity;
import com.vieri.finance.infrastructure.mapper.UserMapper;
import com.vieri.finance.infrastructure.repository.UserJpaRepository;
import com.vieri.finance.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository jpaRepository;

    public UserRepositoryImpl(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = UserMapper.toEntity(user);
        UserEntity saved = jpaRepository.save(entity);
        return UserMapper.toDomain(saved);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
                .map(UserMapper::toDomain);
    }
}

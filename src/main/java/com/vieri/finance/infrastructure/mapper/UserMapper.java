package com.vieri.finance.infrastructure.mapper;

import com.vieri.finance.domain.model.Role;
import com.vieri.finance.domain.model.User;
import com.vieri.finance.infrastructure.entity.UserEntity;

public class UserMapper {

    public static UserEntity toEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getRole().name(),
                user.getCreatedAt()
        );
    }

    public static User toDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getPassword(),
                Role.valueOf(entity.getRole()),
                entity.getCreatedAt()
        );
    }
}

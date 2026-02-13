package com.vieri.finance.infrastructure.repository;

import com.vieri.finance.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findByEmail(String email);

}

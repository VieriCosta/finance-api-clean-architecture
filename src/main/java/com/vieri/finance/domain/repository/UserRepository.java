package com.vieri.finance.domain.repository;

import com.vieri.finance.domain.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {

    User save(User user);

    List<User> findAll();

    Optional<User> findById(UUID id);

    void deleteById(UUID id);
}

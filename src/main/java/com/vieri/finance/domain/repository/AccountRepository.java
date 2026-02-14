package com.vieri.finance.domain.repository;

import com.vieri.finance.domain.model.Account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {

    Account save(Account account);

    List<Account> findAll();

    Optional<Account> findById(UUID id);

    void delete(UUID id);

    void deleteById(UUID id);
}

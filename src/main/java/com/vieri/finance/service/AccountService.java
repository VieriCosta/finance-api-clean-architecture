package com.vieri.finance.service;

import com.vieri.finance.domain.model.Account;
import com.vieri.finance.domain.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repository;

    @Transactional
    public Account create(String name, BigDecimal balance) {
        Account account = Account.builder()
                .name(name)
                .balance(balance)
                .build();

        return repository.save(account);
    }

    public List<Account> findAll() {
        return repository.findAll();
    }

    public Account findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Transactional
    public Account update(UUID id, String name, BigDecimal balance) {
        Account account = findById(id);

        account.setName(name);
        account.setBalance(balance);

        return repository.save(account);
    }

    @Transactional
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}

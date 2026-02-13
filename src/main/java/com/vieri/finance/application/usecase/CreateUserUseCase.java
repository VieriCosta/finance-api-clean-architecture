package com.vieri.finance.application.usecase;

import com.vieri.finance.application.dto.request.CreateAccountRequest;
import com.vieri.finance.application.dto.response.AccountResponse;
import com.vieri.finance.domain.model.Account;
import com.vieri.finance.infrastructure.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateAccountUseCase {

    private final AccountRepository repository;

    public AccountResponse execute(CreateAccountRequest request) {

        Account account = new Account(
                null,
                request.name(),
                request.balance()
        );

        Account saved = repository.save(account);

        return new AccountResponse(
                saved.getId(),
                saved.getName(),
                saved.getBalance()
        );
    }
}

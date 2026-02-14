package com.vieri.finance.application.usecase;

import com.vieri.finance.application.dto.request.CreateAccountRequest;
import com.vieri.finance.application.dto.response.AccountResponse;
import com.vieri.finance.domain.model.Account;
import com.vieri.finance.domain.repository.AccountRepository;
import com.vieri.finance.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateAccountUseCase {

    private final AccountService service;

    public AccountResponse execute(CreateAccountRequest request) {

        Account saved = service.create(
                request.name(),
                request.balance()
        );

        return new AccountResponse(
                saved.getId(),
                saved.getName(),
                saved.getBalance()
        );
    }
}


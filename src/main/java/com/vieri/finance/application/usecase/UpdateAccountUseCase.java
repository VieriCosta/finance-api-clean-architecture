package com.vieri.finance.application.usecase;

import com.vieri.finance.application.dto.request.UpdateAccountRequest;
import com.vieri.finance.application.dto.response.AccountResponse;
import com.vieri.finance.domain.model.Account;
import com.vieri.finance.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UpdateAccountUseCase {

    private final AccountService service;

    public AccountResponse execute(UUID id, UpdateAccountRequest request) {

        Account updated = service.update(
                id,
                request.name(),
                request.balance()
        );

        return new AccountResponse(
                updated.getId(),
                updated.getName(),
                updated.getBalance()
        );
    }
}


package com.vieri.finance.application.usecase;

import com.vieri.finance.application.dto.response.AccountResponse;
import com.vieri.finance.domain.repository.AccountRepository;
import com.vieri.finance.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ListAccountUseCase {

    private final AccountService service;

    public List<AccountResponse> execute() {
        return service.findAll()
                .stream()
                .map(account ->
                        new AccountResponse(
                                account.getId(),
                                account.getName(),
                                account.getBalance()
                        )
                )
                .toList();
    }
}


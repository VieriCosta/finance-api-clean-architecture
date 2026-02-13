package com.vieri.finance.application.usecase;

import com.vieri.finance.application.dto.response.AccountResponse;
import com.vieri.finance.infrastructure.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ListAccountUseCase {

    private final AccountRepository repository;

    public List<AccountResponse> execute() {
        return repository.findAll()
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

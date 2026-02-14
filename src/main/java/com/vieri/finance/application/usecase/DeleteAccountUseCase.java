package com.vieri.finance.application.usecase;

import com.vieri.finance.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DeleteAccountUseCase {

    private final AccountService service;

    public void execute(UUID id) {
        service.delete(id);
    }
}


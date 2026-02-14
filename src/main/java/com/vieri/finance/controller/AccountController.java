package com.vieri.finance.controller;

import com.vieri.finance.application.dto.request.CreateAccountRequest;
import com.vieri.finance.application.dto.request.UpdateAccountRequest;
import com.vieri.finance.application.dto.response.AccountResponse;
import com.vieri.finance.application.usecase.CreateAccountUseCase;
import com.vieri.finance.application.usecase.DeleteAccountUseCase;
import com.vieri.finance.application.usecase.ListAccountUseCase;
import com.vieri.finance.application.usecase.UpdateAccountUseCase;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final CreateAccountUseCase createAccountUseCase;
    private final ListAccountUseCase listAccountUseCase;
    private final UpdateAccountUseCase updateAccountUseCase;
    private final DeleteAccountUseCase deleteAccountUseCase;

    @PostMapping
    public AccountResponse create(@RequestBody @Valid CreateAccountRequest request) {
        return createAccountUseCase.execute(request);
    }

    @GetMapping
    public List<AccountResponse> list() {
        return listAccountUseCase.execute();
    }

    @PutMapping("/{id}")
    public AccountResponse update(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateAccountRequest request
    ) {
        return updateAccountUseCase.execute(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        deleteAccountUseCase.execute(id);
    }
}

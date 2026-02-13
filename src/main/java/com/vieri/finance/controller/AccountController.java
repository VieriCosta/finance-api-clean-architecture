package com.vieri.finance.controller;

import com.vieri.finance.application.dto.request.CreateAccountRequest;
import com.vieri.finance.application.dto.response.AccountResponse;
import com.vieri.finance.application.usecase.CreateAccountUseCase;
import com.vieri.finance.application.usecase.ListAccountUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final CreateAccountUseCase createAccountUseCase;
    private final ListAccountUseCase listAccountUseCase;

    @PostMapping
    public AccountResponse create(@RequestBody @Valid CreateAccountRequest request) {
        return createAccountUseCase.execute(request);
    }

    @GetMapping
    public List<AccountResponse> list() {
        return listAccountUseCase.execute();
    }
}

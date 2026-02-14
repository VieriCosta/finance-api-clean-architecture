package com.vieri.finance.controller;

import com.vieri.finance.application.dto.request.CreateUserRequest;
import com.vieri.finance.application.dto.response.UserResponse;
import com.vieri.finance.application.usecase.CreateUserUseCase;
import com.vieri.finance.application.usecase.ListUserUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final ListUserUseCase listUserUseCase;

    @PostMapping
    public UserResponse create(@RequestBody @Valid CreateUserRequest request) {
        return createUserUseCase.execute(request);
    }

    @GetMapping
    public List<UserResponse> list() {
        return listUserUseCase.execute();
    }
}

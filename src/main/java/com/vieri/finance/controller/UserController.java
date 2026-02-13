package com.vieri.finance.controller;

import com.vieri.finance.application.dto.request.CreateUserRequest;
import com.vieri.finance.application.dto.response.UserResponse;
import com.vieri.finance.application.usecase.CreateUserUseCase;
import com.vieri.finance.domain.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;

    public UserController(CreateUserUseCase createUserUseCase) {
        this.createUserUseCase = createUserUseCase;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody CreateUserRequest request) {

        User user = createUserUseCase.execute(request);

        return ResponseEntity.ok(UserResponse.fromDomain(user));
    }
}

package com.vieri.finance.application.usecase;

import com.vieri.finance.application.dto.request.CreateUserRequest;
import com.vieri.finance.application.dto.response.UserResponse;
import com.vieri.finance.domain.model.Role;
import com.vieri.finance.domain.model.User;
import com.vieri.finance.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository repository;

    public UserResponse execute(CreateUserRequest request) {

        Role role = Role.valueOf(request.getRole().toUpperCase());

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(role)
                .build();

        User saved = repository.save(user);

        return new UserResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail()
        );
    }
}

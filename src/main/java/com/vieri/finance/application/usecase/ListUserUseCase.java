package com.vieri.finance.application.usecase;

import com.vieri.finance.application.dto.response.UserResponse;
import com.vieri.finance.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ListUserUseCase {

    private final UserRepository repository;

    public List<UserResponse> execute() {
        return repository.findAll()
                .stream()
                .map(user ->
                        new UserResponse(
                                user.getId(),
                                user.getName(),
                                user.getEmail()
                        )
                )
                .toList();
    }
}

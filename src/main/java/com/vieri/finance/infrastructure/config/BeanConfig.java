package com.vieri.finance.infrastructure.config;

import com.vieri.finance.application.usecase.CreateUserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.vieri.finance.domain.repository.UserRepository;

@Configuration
public class BeanConfig {

    @Bean
    public CreateUserUseCase createUserUseCase(UserRepository userRepository) {
        return new CreateUserUseCase(userRepository);
    }
}

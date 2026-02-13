package com.vieri.finance.application.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record CreateAccountRequest(

        @NotBlank(message = "Name is required")
        String name,

        @NotNull(message = "Initial balance is required")
        BigDecimal balance
) {}

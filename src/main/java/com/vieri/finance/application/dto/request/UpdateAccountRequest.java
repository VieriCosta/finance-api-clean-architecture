package com.vieri.finance.application.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record UpdateAccountRequest(

        @NotBlank
        String name,

        @NotNull
        BigDecimal balance
) {}

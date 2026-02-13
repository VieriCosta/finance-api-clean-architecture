package com.vieri.finance.application.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        String name,
        BigDecimal balance
) {}

package com.vieri.finance.infrastructure.mapper;

import com.vieri.finance.domain.model.Account;
import com.vieri.finance.infrastructure.entity.AccountEntity;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public Account toDomain(AccountEntity entity) {
        return Account.builder()
                .id(entity.getId())
                .name(entity.getName())
                .balance(entity.getBalance())
                .build();
    }

    public AccountEntity toEntity(Account account) {
        return AccountEntity.builder()
                .id(account.getId())
                .name(account.getName())
                .balance(account.getBalance())
                .build();
    }
}

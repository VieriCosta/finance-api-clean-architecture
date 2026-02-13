package com.vieri.finance.infrastructure.repository;

import com.vieri.finance.domain.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
}

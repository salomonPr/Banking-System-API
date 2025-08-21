package com.api.banking_system.repository;

import com.api.banking_system.container.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}

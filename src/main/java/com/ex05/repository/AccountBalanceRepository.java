package com.ex05.repository;

import com.ex05.model.entity.AccountBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountBalanceRepository
        extends JpaRepository<AccountBalance, String> {
}

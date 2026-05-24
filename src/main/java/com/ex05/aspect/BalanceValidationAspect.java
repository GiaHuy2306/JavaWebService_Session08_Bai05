package com.ex05.aspect;

import com.ex05.exception.InsufficientFundsException;
import com.ex05.model.entity.AccountBalance;
import com.ex05.repository.AccountBalanceRepository;
import com.ex05.security.UserContext;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
@Order(3)
public class BalanceValidationAspect {

    private final AccountBalanceRepository
            repository;

    @Before("""
        execution(
            * com.ex05.service..*.placeOrder(..)
        )
        && args(stockCode,
                quantity,
                price,
                orderType)
    """)
    public void validateBalance(
            String stockCode,
            Integer quantity,
            Double price,
            String orderType) {

        if (!"BUY".equals(orderType)) {
            return;
        }

        String username =
                UserContext.getUsername();

        AccountBalance balance =
                repository.findById(username)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Account not found"
                                ));

        double required =
                quantity * price;

        if (balance.getCashAvailable()
                < required) {

            throw new InsufficientFundsException(
                    "Insufficient funds"
            );
        }
    }
}

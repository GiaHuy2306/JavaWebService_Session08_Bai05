package com.ex05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before("""
        execution(
            * com.ex05.service..*.placeOrder(..)
        )
    """)
    public void log(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();

        System.out.println(
                "[LOG] New order: "
                        + Arrays.toString(args)
        );
    }
}

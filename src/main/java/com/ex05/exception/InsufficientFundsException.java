package com.ex05.exception;

public class InsufficientFundsException
        extends RuntimeException {

    public InsufficientFundsException(
            String message) {

        super(message);
    }
}

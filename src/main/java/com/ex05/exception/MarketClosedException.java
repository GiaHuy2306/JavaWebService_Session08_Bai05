package com.ex05.exception;

public class MarketClosedException
        extends RuntimeException {

    public MarketClosedException(
            String message) {

        super(message);
    }
}

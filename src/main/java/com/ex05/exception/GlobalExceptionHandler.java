package com.ex05.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            MarketClosedException.class
    )
    public ResponseEntity<?> handleMarket(
            MarketClosedException ex) {

        return buildResponse(ex.getMessage());
    }

    @ExceptionHandler(
            InsufficientFundsException.class
    )
    public ResponseEntity<?> handleFunds(
            InsufficientFundsException ex) {

        return buildResponse(ex.getMessage());
    }

    @ExceptionHandler(
            MarginViolationException.class
    )
    public ResponseEntity<?> handleMargin(
            MarginViolationException ex) {

        return buildResponse(ex.getMessage());
    }

    private ResponseEntity<?> buildResponse(
            String message) {

        Map<String, Object> map
                = new HashMap<>();

        map.put("status", 400);

        map.put("error", "Bad Request");

        map.put("message", message);

        map.put(
                "timestamp",
                LocalDateTime.now()
        );

        return ResponseEntity
                .badRequest()
                .body(map);
    }
}

package com.ex05.service;

public interface PlaceOrderService {

    void placeOrder(
            String stockCode,
            Integer quantity,
            Double price,
            String orderType
    );
}

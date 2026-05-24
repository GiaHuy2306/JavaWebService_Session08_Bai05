package com.ex05.controller;

import com.ex05.model.dto.PlaceOrderRequestDTO;
import com.ex05.service.PlaceOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Validated
public class OrderController {

    private final PlaceOrderService service;

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(
            @Valid
            @RequestBody
            PlaceOrderRequestDTO dto) {

        if (dto.getQuantity() % 100 != 0) {

            throw new RuntimeException(
                    "Quantity must be multiple of 100"
            );
        }

        service.placeOrder(
                dto.getStockCode(),
                dto.getQuantity(),
                dto.getPrice(),
                dto.getOrderType()
        );

        return ResponseEntity.ok(
                "Order placed"
        );
    }
}

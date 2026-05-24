package com.ex05.service;

import com.ex05.exception.MarginViolationException;
import com.ex05.model.entity.StockOrder;
import com.ex05.repository.StockOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaceOrderServiceImpl
        implements PlaceOrderService {

    private final StockOrderRepository repository;

    @Override
    public void placeOrder(
            String stockCode,
            Integer quantity,
            Double price,
            String orderType) {

        double referencePrice = 100.0;

        double diff =
                Math.abs(price - referencePrice);

        double percent =
                (diff / referencePrice) * 100;

        if (percent > 7) {

            throw new MarginViolationException(
                    "Price exceeds 7% limit"
            );
        }

        StockOrder order = new StockOrder();

        order.setStockCode(stockCode);
        order.setQuantity(quantity);
        order.setPrice(price);
        order.setOrderType(orderType);

        repository.save(order);
    }
}

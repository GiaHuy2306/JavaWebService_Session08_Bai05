package com.ex05.repository;

import com.ex05.model.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockOrderRepository
        extends JpaRepository<StockOrder, Long> {
}

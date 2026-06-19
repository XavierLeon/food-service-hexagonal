package com.xleon.food.service.hexagonal.domain.port.output;

import com.xleon.food.service.hexagonal.domain.dto.FoodOrder;

public interface OrderRepositoryPort {
    void saveOrder(FoodOrder order);
    String findById(String orderId);
}

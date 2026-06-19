package com.xleon.food.service.hexagonal.domain.service;

import com.xleon.food.service.hexagonal.domain.dto.FoodOrder;
import com.xleon.food.service.hexagonal.domain.port.input.PlaceOrderPort;
import com.xleon.food.service.hexagonal.domain.port.input.TrackOrderPort;
import com.xleon.food.service.hexagonal.domain.port.output.OrderRepositoryPort;

public class FoodOrderService implements PlaceOrderPort, TrackOrderPort {
    private final OrderRepositoryPort orderRepositoryPort;

    public FoodOrderService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public void placeOrder(FoodOrder order) {
            orderRepositoryPort.saveOrder(order);
    }

    @Override
    public String trackOrder(String orderId) {
       return orderRepositoryPort.findById(orderId);

    }
}

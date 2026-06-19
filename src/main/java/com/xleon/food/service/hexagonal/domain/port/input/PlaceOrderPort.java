package com.xleon.food.service.hexagonal.domain.port.input;

import com.xleon.food.service.hexagonal.domain.dto.FoodOrder;

public interface PlaceOrderPort {

    void placeOrder(FoodOrder order);


}

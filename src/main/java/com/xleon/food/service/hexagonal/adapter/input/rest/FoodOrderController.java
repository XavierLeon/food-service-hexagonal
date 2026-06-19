package com.xleon.food.service.hexagonal.adapter.input.rest;

import com.xleon.food.service.hexagonal.domain.dto.FoodOrder;
import com.xleon.food.service.hexagonal.domain.port.input.PlaceOrderPort;
import com.xleon.food.service.hexagonal.domain.port.input.TrackOrderPort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class FoodOrderController {
    private final PlaceOrderPort placeOrderPort;
    private final TrackOrderPort trackOrderPort;

    public FoodOrderController(PlaceOrderPort placeOrderPort, TrackOrderPort trackOrderPort) {
        this.placeOrderPort = placeOrderPort;
        this.trackOrderPort = trackOrderPort;
    }
    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody FoodOrder order){
        placeOrderPort.placeOrder(order);
        return ResponseEntity.ok("Order Placed");
    }
}

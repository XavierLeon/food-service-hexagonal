package com.xleon.food.service.hexagonal.config;

import com.xleon.food.service.hexagonal.domain.port.output.OrderRepositoryPort;
import com.xleon.food.service.hexagonal.domain.service.FoodOrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderConfig {
    @Bean
    public FoodOrderService foodOrderService(OrderRepositoryPort port){
        return new FoodOrderService(port);
    }


}

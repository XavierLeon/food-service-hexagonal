package com.xleon.food.service.hexagonal.adapter.output.repository;

import com.xleon.food.service.hexagonal.adapter.output.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataOrderRepository extends JpaRepository<OrderEntity,String> {
}

package com.interntest.inventorymanagment.repository;

import com.interntest.inventorymanagment.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}

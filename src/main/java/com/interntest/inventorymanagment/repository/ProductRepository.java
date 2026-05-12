package com.interntest.inventorymanagment.repository;

import com.interntest.inventorymanagment.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

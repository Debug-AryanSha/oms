package com.interntest.inventorymanagment.util;

import com.interntest.inventorymanagment.dto.OrderResponseDto;
import com.interntest.inventorymanagment.dto.ProductDto;
import com.interntest.inventorymanagment.dto.ProductResponseDto;
import com.interntest.inventorymanagment.dto.UserResponseDto;
import com.interntest.inventorymanagment.entity.Order;
import com.interntest.inventorymanagment.entity.Product;
import com.interntest.inventorymanagment.entity.User;
import com.interntest.inventorymanagment.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class CommonUtil {

    public boolean isValidProductValidation(Map<Long, Integer> productList, List<ProductDto> requestProductList) {
        for (ProductDto p : requestProductList) {
            Integer stock = productList.getOrDefault(p.getId(), 0);
            if (stock < p.getQuantity())
                return false;
        }
        return true;
    }

    public ProductResponseDto mapToProductDto(Product product) {
        return ProductResponseDto.builder()
                .id(product.getId())
                .price(product.getPrice())
                .name(product.getName())
                .quantity(product.getStockQuantity())
                .build();
    }

    public UserResponseDto mapToUserDto(User savedUser) {
        return UserResponseDto.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(String.valueOf(savedUser.getRole()))
                .createdAt(savedUser.getCreatedAt())
                .build();
    }

    public OrderResponseDto mapToOrderDto(Order order){
        return OrderResponseDto.builder()
                .id(order.getId())
                .status(order.getStatus())
                .totalAmount(order.getTotalAmount())
                .orderedAt(order.getOrderedAt())
                .build();
    }

    public List<OrderResponseDto> mapToOrderDtoList(List<Order> orders) {
        return orders.stream()
                .map(this ::mapToOrderDto)
                .toList();
    }
}

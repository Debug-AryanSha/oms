package com.interntest.inventorymanagment.service.impl;

import com.interntest.inventorymanagment.dto.OrderPlaceResponseDto;
import com.interntest.inventorymanagment.dto.PlaceOrderRequestDto;
import com.interntest.inventorymanagment.dto.ProductDto;
import com.interntest.inventorymanagment.dto.UpdateOrderStatusDto;
import com.interntest.inventorymanagment.entity.Order;
import com.interntest.inventorymanagment.entity.Product;
import com.interntest.inventorymanagment.entity.User;
import com.interntest.inventorymanagment.enums.Status;
import com.interntest.inventorymanagment.exception.GenericException;
import com.interntest.inventorymanagment.repository.ProductRepository;
import com.interntest.inventorymanagment.repository.UserRepository;
import com.interntest.inventorymanagment.service.OrderService;
import com.interntest.inventorymanagment.util.CommonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements OrderService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CommonUtil commonUtil;

    @Override
    public OrderPlaceResponseDto placeNewOrder(PlaceOrderRequestDto requestDto) {

        User existingUser = userRepository.findById(requestDto.getUserId()).orElse(null);

        if(Objects.isNull(existingUser))
            throw new GenericException("Invalid user id : " + requestDto.getUserId());

        List<Product> requestedProducts = productRepository.findAllById(requestDto.getProducts()
                .stream()
                .map(ProductDto::getId)
                .toList());

        Map<Long, Integer> productStockMap = requestedProducts.stream()
                .collect(Collectors.toMap(Product::getId, Product::getStockQuantity));

        if (!commonUtil.isValidProductValidation(productStockMap, requestDto.getProducts())) {
            throw new GenericException("Invalid Order, Product not in stock");
        }


        Order newOrder = Order.builder()
                .user(existingUser)
                .status(Status.PENDING)
                .build();
        return null;
    }

    @Override
    public Object getOrderDetailWithItems(Long id) {
        return null;
    }

    @Override
    public Object updateOrderStatus(Long id, UpdateOrderStatusDto requestDto) {
        return null;
    }

    @Override
    public Object cancelPendingOrder(Long id) {
        return null;
    }
}

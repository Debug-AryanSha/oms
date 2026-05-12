package com.interntest.inventorymanagment.service;

import com.interntest.inventorymanagment.dto.OrderPlaceResponseDto;
import com.interntest.inventorymanagment.dto.PlaceOrderRequestDto;
import com.interntest.inventorymanagment.dto.UpdateOrderStatusDto;

public interface OrderService {
    OrderPlaceResponseDto placeNewOrder(PlaceOrderRequestDto requestDto);

    Object getOrderDetailWithItems(Long id);

    Object updateOrderStatus(Long id, UpdateOrderStatusDto requestDto);

    Object cancelPendingOrder(Long id);
}

package com.interntest.inventorymanagment.controller;

import com.interntest.inventorymanagment.dto.PlaceOrderRequestDto;
import com.interntest.inventorymanagment.dto.UpdateOrderStatusDto;
import com.interntest.inventorymanagment.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> placeNewOrder(@RequestBody @Valid PlaceOrderRequestDto requestDto) {
        return ResponseEntity.ok(orderService.placeNewOrder(requestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderDetailsWithItems(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderDetailWithItems(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestBody UpdateOrderStatusDto requestDto) {
        return ResponseEntity.ok(orderService.updateOrderStatus(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelPendingOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancelPendingOrder(id));
    }
}

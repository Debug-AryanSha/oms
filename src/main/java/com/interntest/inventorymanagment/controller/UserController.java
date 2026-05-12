package com.interntest.inventorymanagment.controller;

import com.interntest.inventorymanagment.dto.OrderResponseDto;
import com.interntest.inventorymanagment.dto.UserRequestDto;
import com.interntest.inventorymanagment.dto.UserResponseDto;
import com.interntest.inventorymanagment.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDto> registerNewUser(@RequestBody UserRequestDto userRequestDto) {
        return ResponseEntity.ok(userService.registerNewUser(userRequestDto));
    }

    @GetMapping("/{id}/orders")
    public ResponseEntity<List<OrderResponseDto>> getAllOrdersByUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getAllOrdersByUserId(id));
    }
}


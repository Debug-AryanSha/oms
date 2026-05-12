package com.interntest.inventorymanagment.service;

import com.interntest.inventorymanagment.dto.OrderResponseDto;
import com.interntest.inventorymanagment.dto.UserRequestDto;
import com.interntest.inventorymanagment.dto.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto registerNewUser(UserRequestDto userRequestDto);

    List<OrderResponseDto> getAllOrdersByUserId(Long id);
}

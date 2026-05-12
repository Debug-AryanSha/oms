package com.interntest.inventorymanagment.service.impl;

import com.interntest.inventorymanagment.dto.OrderResponseDto;
import com.interntest.inventorymanagment.dto.UserRequestDto;
import com.interntest.inventorymanagment.dto.UserResponseDto;
import com.interntest.inventorymanagment.entity.Order;
import com.interntest.inventorymanagment.entity.User;
import com.interntest.inventorymanagment.enums.UserRole;
import com.interntest.inventorymanagment.exception.GenericException;
import com.interntest.inventorymanagment.repository.OrderRepository;
import com.interntest.inventorymanagment.repository.UserRepository;
import com.interntest.inventorymanagment.service.UserService;
import com.interntest.inventorymanagment.util.CommonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final CommonUtil commonUtil;

    @Override
    public UserResponseDto registerNewUser(UserRequestDto userRequestDto) {
        User existingUser = userRepository.findByEmail(userRequestDto.getEmail())
                .orElse(null);

        if(existingUser != null)
            throw new GenericException("User already registered with email : "+ userRequestDto.getEmail());

        String hashedPassword = userRequestDto.getPassword();

        User newUser = User.builder()
                .name(userRequestDto.getName())
                .email(userRequestDto.getEmail())
                .role(UserRole.USER)
                .createdAt(LocalDateTime.now())
                .password(hashedPassword)
                .active(true)
                .build();

        User savedUser = userRepository.save(newUser);
        return commonUtil.mapToUserDto(savedUser);
    }

    @Override
    public List<OrderResponseDto> getAllOrdersByUserId(Long id) {

        if(id == null)
            throw new GenericException("Found null Id in request");

        List<Order> ordersByUserId = orderRepository.findAllByUserId(id);

        return commonUtil.mapToOrderDtoList(ordersByUserId);
    }
}

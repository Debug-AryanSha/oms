package com.interntest.inventorymanagment.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {
    Long id;

    String name;

    String email;

    String role;

    LocalDateTime createdAt;
}

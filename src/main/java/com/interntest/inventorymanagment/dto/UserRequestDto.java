package com.interntest.inventorymanagment.dto;

import jakarta.validation.constraints.Email;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDto {
    String name;

    @Email
    String email;

    String password;
}

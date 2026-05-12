package com.interntest.inventorymanagment.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponseDto {
    Long id;

    String name;

    BigDecimal price;

    Integer quantity;
}

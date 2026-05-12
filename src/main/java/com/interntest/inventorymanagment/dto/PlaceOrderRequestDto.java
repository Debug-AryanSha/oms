package com.interntest.inventorymanagment.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlaceOrderRequestDto {
    @NotNull
    Long userId;

    List<ProductDto> products;
}

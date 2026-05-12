package com.interntest.inventorymanagment.dto;

import com.interntest.inventorymanagment.enums.Status;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderPlaceResponseDto {
    Status status;
    BigDecimal totalAmount;
    List<ProductResponseDto> items;
    LocalDateTime orderedAt;
}

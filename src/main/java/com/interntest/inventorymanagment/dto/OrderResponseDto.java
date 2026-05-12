package com.interntest.inventorymanagment.dto;

import com.interntest.inventorymanagment.enums.Status;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDto {
    Long id;

    Status status;

    BigDecimal totalAmount;

    LocalDateTime orderedAt;
}

package com.interntest.inventorymanagment.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateStockDto {
    Integer newStockQuantity;
}

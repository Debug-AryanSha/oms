package com.interntest.inventorymanagment.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponseDto {
    LocalDateTime timestamp = LocalDateTime.now();
    int status;
    String error;
    String message;
    String path;

    public ErrorResponseDto(int i, String error, String message) {
        this.status = i;
        this.error = error;
        this.message = message;
    }
}

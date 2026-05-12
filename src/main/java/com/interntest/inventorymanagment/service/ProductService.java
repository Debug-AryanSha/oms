package com.interntest.inventorymanagment.service;

import com.interntest.inventorymanagment.dto.ProductResponseDto;
import com.interntest.inventorymanagment.dto.UpdateStockDto;
import com.interntest.inventorymanagment.entity.Product;

public interface ProductService {

    ProductResponseDto getProductById(Long id);

    ProductResponseDto updateStockForProduct(Long id, UpdateStockDto requestDto);
}

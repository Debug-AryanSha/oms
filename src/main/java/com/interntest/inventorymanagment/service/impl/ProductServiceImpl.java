package com.interntest.inventorymanagment.service.impl;

import com.interntest.inventorymanagment.dto.ProductResponseDto;
import com.interntest.inventorymanagment.dto.UpdateStockDto;
import com.interntest.inventorymanagment.entity.Product;
import com.interntest.inventorymanagment.exception.GenericException;
import com.interntest.inventorymanagment.repository.ProductRepository;
import com.interntest.inventorymanagment.service.ProductService;
import com.interntest.inventorymanagment.util.CommonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CommonUtil commonUtil;

    @Override
    public ProductResponseDto getProductById(Long id) {
        if (id == null)
            throw new GenericException("Cannot find products with null ID");

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new GenericException("Product not found with id : " + id));

        return commonUtil.mapToProductDto(product);
    }

    @Override
    public ProductResponseDto updateStockForProduct(Long id, UpdateStockDto requestDto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new GenericException("Product not found with id : " + id));

        product.setStockQuantity(requestDto.getNewStockQuantity());

        Product savedProduct = productRepository.save(product);

        return commonUtil.mapToProductDto(savedProduct);
    }
}

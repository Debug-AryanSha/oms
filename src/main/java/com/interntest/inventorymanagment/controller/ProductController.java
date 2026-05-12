package com.interntest.inventorymanagment.controller;

import com.interntest.inventorymanagment.dto.ProductResponseDto;
import com.interntest.inventorymanagment.dto.UpdateStockDto;
import com.interntest.inventorymanagment.entity.Product;
import com.interntest.inventorymanagment.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(@RequestParam Integer page, @RequestParam Integer size) {
        return null;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductResponseDto> updateStock(@PathVariable Long id, @RequestBody UpdateStockDto requestDto) {
        return ResponseEntity.ok(productService.updateStockForProduct(id, requestDto));
    }
}

package com.example.controller;

import com.example.dto.ProductCommandRequestDto;
import com.example.entity.Product;
import com.example.service.ProductCommandService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/commands/products")   
@RequiredArgsConstructor
public class ProductCommandController {

    private final ProductCommandService productCommandService;

    
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody ProductCommandRequestDto dto) {

        Product created = productCommandService.createProduct(dto);

        return ResponseEntity.ok(created);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody ProductCommandRequestDto dto) {

        Product updated = productCommandService.updateProduct(id, dto);

        return ResponseEntity.ok(updated);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {

        productCommandService.deleteProduct(id);

        return ResponseEntity.ok("Product deleted " + id);
    }
}
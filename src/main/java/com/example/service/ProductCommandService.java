package com.example.service;

import com.example.dto.ProductCommandRequestDto;
import com.example.entity.Product;
import com.example.repository.ProductCommandRepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;



@Service
@Slf4j
@RequiredArgsConstructor
public class ProductCommandService {
  
    private final ProductCommandRepo productRepo;

    
    
    
    public Product createProduct(ProductCommandRequestDto dto) {

        Product product = new Product();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        Product saved = productRepo.save(product);

        log.info("Product created with id: {}", saved.getId());

        return saved;
    }

    
    
    public Product updateProduct(Long id, ProductCommandRequestDto dto) {

        Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found  " + id));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        Product updated = productRepo.save(product);

        log.info("Product updated with id: {}", updated.getId());

        return updated;
    }

   
    public void deleteProduct(Long id) {

        if (!productRepo.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }

        productRepo.deleteById(id);

        log.info("Product deleted with id: {}", id);
    }
}

package com.example.service;

import com.example.entity.Product;
import com.example.repository.ProductRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

	@Autowired
	private ProductRepo productRepo;

	public Product createProduct(Product product) {
		return productRepo.save(product);
	}

	public Product updateProduct(long id, Product product) {

		Optional<Product> optionalProduct = productRepo.findById(id);

		if (!optionalProduct.isPresent()) {
			throw new RuntimeException("Product not found");
		}

		Product existingProduct = optionalProduct.get();

		existingProduct.setName(product.getName());
		existingProduct.setDescription(product.getDescription());
		existingProduct.setPrice(product.getPrice());

		return productRepo.save(existingProduct);
	}
}
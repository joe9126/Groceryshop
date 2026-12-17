package com.joeowaga.learnrestapi.Service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.joeowaga.learnrestapi.Entity.Product;
import com.joeowaga.learnrestapi.Repository.ProductRepository;

@Service
public class ProductService {

	private final ProductRepository productRepository;
	
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	public Product createProduct(Product product) {
		return productRepository.save(product);
	}
	
	public Product findProduct(UUID id) {
		return productRepository.findById(id);
	}
	
	public List<Product> findAllProducts() {
		return productRepository.findAll();
	}
	
	public boolean deleteProduct(UUID id) {
		return productRepository.deleteProduct(id);
	}
}

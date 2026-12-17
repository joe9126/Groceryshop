package com.joeowaga.learnrestapi.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joeowaga.learnrestapi.Entity.Product;
import com.joeowaga.learnrestapi.Service.ProductService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}
	
	@PostMapping("/create")
	public Product createProduct(@RequestBody @Valid Product product) {
		return productService.createProduct(product);
	}
	
	@GetMapping
	public List<Product> getAllProducts(){
		return productService.findAllProducts();
	}
	
	@GetMapping("/{productId}")
	public Product getProduct(@PathVariable UUID productId) {
		return productService.findProduct(productId);
	}
	
	@DeleteMapping("/drop/{productId}")
	public boolean dropProduct(@PathVariable UUID productId) {
		return productService.deleteProduct(productId);
	}
}

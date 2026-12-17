package com.joeowaga.learnrestapi.Repository;

import java.util.List;
import java.util.UUID;

import com.joeowaga.learnrestapi.Entity.Product;

public interface ProductRepository{
	Product save(Product product);
	Product findById(UUID id);
	List<Product> findAll();
	boolean deleteProduct(UUID id);
}

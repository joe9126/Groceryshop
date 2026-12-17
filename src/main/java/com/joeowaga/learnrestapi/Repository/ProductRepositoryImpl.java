package com.joeowaga.learnrestapi.Repository;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.joeowaga.learnrestapi.Entity.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository //registers class as a spring-managed bean
@Transactional // ensures database operations run in transactions 
public class ProductRepositoryImpl implements ProductRepository{

	@PersistenceContext
	private EntityManager entityManager;
	
	@Override
	public Product save(Product product) {
		 entityManager.persist(product);
		 return product;
	}
	
	@Override
	public Product findById(UUID id) {
		return entityManager.find(Product.class, id);
	}
	
	@Override
	public List<Product> findAll(){
		return entityManager.createQuery("SELECT p from Product p", Product.class).getResultList();
	}
	
	@Override
	public boolean deleteProduct(UUID id) {
		Product product = entityManager.find(Product.class, id);
		if(product !=null) {
		entityManager.remove(product);
		return true;
		}
		return false;
	}
}

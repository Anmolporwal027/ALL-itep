package com.spring.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring.entity.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class ProductDaoImpl implements ProductDao {
	
	@PersistenceContext
	EntityManager em;
	
	
	@Override
	public void AddProduct(Product p) {
		em.persist(p);
	}
	
	@Override
	public Product getProductById(int id) {
		return em.find(Product.class, id);
	}
	
	@Override
	public List<Product> getAllProduct(){
		return em.createQuery("from Product",Product.class).getResultList();
	}
	
	@Override
	public Product UpdateProduct(Product p) {
		return em.merge(p);
	}
}

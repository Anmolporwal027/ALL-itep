package com.spring.dao;

import java.util.List;

import com.spring.entity.Product;

public interface ProductDao {
	public void AddProduct(Product p);
	public Product getProductById(int i);
	public List<Product> getAllProduct();
	public Product UpdateProduct(Product p);
}

package com.spring.service;

import java.util.List;

import com.spring.entity.Product;

public interface ProductService {
	public void AddProduct(Product p);
	public Product getProductById(int i);
	public List<Product> getAllProduct();
	public Product UpdateProduct(Product p);
}

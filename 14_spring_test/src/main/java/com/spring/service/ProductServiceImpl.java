package com.spring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring.dao.ProductDao;
import com.spring.entity.Product;


@Service
public class ProductServiceImpl implements ProductService {
	
	ProductDao dao;
	
	public ProductServiceImpl(ProductDao dao) {
		this.dao = dao;
	}
	
	@Override
	public void AddProduct(Product p) {
		dao.AddProduct(p);
	}
	
	@Override
	public Product getProductById(int i) {
		return dao.getProductById(i);
	}
	
	@Override
	public List<Product> getAllProduct(){
		return dao.getAllProduct();
	}
	
	@Override
	public Product UpdateProduct(Product p) {
		return dao.UpdateProduct(p);
	}
}

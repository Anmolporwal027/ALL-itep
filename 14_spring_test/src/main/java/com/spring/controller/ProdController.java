package com.spring.controller;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.entity.Product;
import com.spring.service.ProductService;

@Controller
@Component
public class ProdController{
	private ProductService productService;
	
	public ProdController(ProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping("/")
	public String getIndex() {
		return "index";
	}
	
	@GetMapping("/addProduct")
    public String addProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "addProduct";
    }

    @PostMapping("/saveProduct")
    public String saveProduct(@ModelAttribute Product product) {
        productService.AddProduct(product);
        return "viewProduct";
    }

    @GetMapping("/viewProduct")
    public String viewProduct(Model model) {
        model.addAttribute("productList", productService.getAllProduct());
        return "viewProduct";
    }
}
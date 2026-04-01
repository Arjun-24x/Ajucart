package com.aju.ajucart.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aju.ajucart.entity.product;
import com.aju.ajucart.service.productService;

@RestController
@RequestMapping("/api/products")
public class productController {
    @Autowired
	private productService productService;
	
    @GetMapping
	public Map<String, Object> getAllProducts(@RequestParam(defaultValue="0") int page , @RequestParam(defaultValue = "5")int size ) {
	
		return productService.getAllProducts(page,size);
	}
    
    @GetMapping("/{id}")
    public product getProductById(@PathVariable Long id) {
    	return productService.getProductById(id);
    }
    
    @GetMapping("/search")
    public List<product> searchProducts(@RequestParam(required = false) String category,@RequestParam(required = false) double minprice,@RequestParam(required = false) double maxprice,@RequestParam(required = false) String keyword,@RequestParam(required = false) Double ratings){
    	return productService.searchProducts(category,minprice,maxprice,keyword,ratings);
    }
}

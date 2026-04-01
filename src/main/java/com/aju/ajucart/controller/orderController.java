package com.aju.ajucart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aju.ajucart.dto.createOrderRequest;
import com.aju.ajucart.dto.orderCreated;
import com.aju.ajucart.entity.order;
import com.aju.ajucart.service.orderService;

@RestController
@RequestMapping("/api/orders")
public class orderController {
    
	@Autowired
	private orderService orderService;
	
	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody createOrderRequest orderRequest){
		orderCreated orderCreated = orderService.createOrder(orderRequest);
		return ResponseEntity.ok().body(orderCreated);
	}
	
		@GetMapping("/{referenceId}")
		public ResponseEntity<?> getOrder(@PathVariable String referenceId){
			order order = orderService.getOrder(referenceId);
			return ResponseEntity.ok().body(order);
		}
	
}

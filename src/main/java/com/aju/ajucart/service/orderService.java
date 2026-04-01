package com.aju.ajucart.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aju.ajucart.dto.createOrderRequest;
import com.aju.ajucart.dto.orderCreated;
import com.aju.ajucart.dto.orderItemDto;
import com.aju.ajucart.entity.order;
import com.aju.ajucart.entity.orderItem;
import com.aju.ajucart.entity.product;
import com.aju.ajucart.repository.orderRepository;
import com.aju.ajucart.repository.productRepository;

@Service
public class orderService {
	
	@Autowired
	private productRepository productrepo;
	
	@Autowired
	private orderRepository orderrepo;
	
    public orderCreated  createOrder(createOrderRequest orderRequest) {
    	order order = new order();
    	order.setStatus("pending");
    	double totalOrderAmount =0;
    	
    	
    	for(orderItemDto item: orderRequest.getOrderItems() ) {
    		orderItem orderItem = new orderItem();
    		orderItem.setName(item.getName());
    		orderItem.setImage(item.getImage());
    		orderItem.setPrice(item.getPrice());
    		orderItem.setQuantity(item.getQuantity());
    		
    		product product = productrepo.findById(item.getProductId()).orElseThrow(()-> new RuntimeException("product not found"));
    		orderItem.setProduct(product);
    		totalOrderAmount = item.getPrice() * item.getQuantity();
    		
    		order.getOrderItems().add(orderItem);
    		
    	}
		order.setTotalItemsAmt(totalOrderAmount);
		double totalAmount =0;
		double taxAmount =10;
		
		totalAmount = totalOrderAmount + taxAmount;
		order.setTotalItemsAmt(totalAmount);
		order.setTaxAmt(taxAmount);
		String refId = UUID.randomUUID().toString();
		order.setreferenceId(refId);
		orderrepo.save(order);
		return new orderCreated(refId);
		
		

    }

	public order getOrder(String referenceId) {
            return orderrepo.findByReferenceId(referenceId).orElseThrow(() -> new RuntimeException("no order found with reference id"));	
	}
}

package com.aju.ajucart.dto;

import java.util.List;

public class createOrderRequest {
     private List<orderItemDto> orderItems;

	public List<orderItemDto> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<orderItemDto> orderItems) {
		this.orderItems = orderItems;
	}

	public createOrderRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
}

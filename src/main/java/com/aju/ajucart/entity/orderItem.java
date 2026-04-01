package com.aju.ajucart.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class orderItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
   private String name;
   private Integer Quantity;
   private String image;
   private Double price;
   
   @ManyToOne
   @JoinColumn(name = "order_id")
   private product product;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Integer getQuantity() {
	return Quantity;
}
public void setQuantity(Integer object) {
	Quantity = object;
}
public String getImage() {
	return image;
}
public void setImage(String image) {
	this.image = image;
}
public Double getPrice() {
	return price;
}
public void setPrice(Double price) {
	this.price = price;
}
public product getProduct() {
	return product;
}
public void setProduct(product product) {
	this.product = product;
}
public orderItem(String name, Integer quantity, String image, Double price, com.aju.ajucart.entity.product product) {
	super();
	this.name = name;
	Quantity = quantity;
	this.image = image;
	this.price = price;
	this.product = product;
}
public orderItem() {
	super();
	// TODO Auto-generated constructor stub
}
}

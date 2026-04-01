package com.aju.ajucart.dto;

public class orderItemDto {
	   private String name;
	   private Integer Quantity;
	   private String image;
	   private Double price;
	   private Long productId;
	   
	   
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getQuantity() {
		return Quantity;
	}
	public void setQuantity(Integer quantity) {
		Quantity = quantity;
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
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public orderItemDto(String name, Integer quantity, String image, Double price, Long productId) {
		super();
		this.name = name;
		Quantity = quantity;
		this.image = image;
		this.price = price;
		this.productId = productId;
	}
	public orderItemDto() {
		super();
		// TODO Auto-generated constructor stub
	}
}

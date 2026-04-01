package com.aju.ajucart.dto;

import jakarta.validation.constraints.NotNull;

public class productsReviewDto {
	@NotNull(message = "product id is required")
     private Long productId;
	@NotNull(message = "product comments is required")
     private String comment;
	@NotNull(message = "product rating is required")
     private Double rating;
     
     
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	public productsReviewDto() {
		super();
		// TODO Auto-generated constructor stub
	}
     
}

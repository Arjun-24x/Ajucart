package com.aju.ajucart.dto;

import java.util.List;

import com.aju.ajucart.entity.productImage;
import com.aju.ajucart.entity.productReview;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class productDto {
  
	    private Long id;
	 	private String name;	
	    private double price;	
	    private String description;	
		public List<imageDto> getImages() {
			return images;
		}
		public void setImages(List<imageDto> images) {
			this.images = images;
		}

		private String category;
	    private String seller;    
	    private Integer stock;	    
	    private Integer noOfReviews= 0;
	    private double ratings = 0.0;
	   
	    private List<imageDto> images;
	    
	    public List<productsReviewDto> getReview() {
			return review;
		}
		public void setReview(List<productsReviewDto> review) {
			this.review = review;
		}
	
	    private List<productsReviewDto> review;
	    
	    
	//GETTERS AND SETTERS 
	     public long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getCategory() {
			return category;
		}
		public void setCategory(String category) {
			this.category = category;
		}
		public double getRatings() {
			return ratings;
		}
		public void setRatings(double ratings) {
			this.ratings = ratings;
		}
		public String getSeller() {
			return seller;
		}
		public void setSeller(String seller) {
			this.seller = seller;
		}
		public Integer getStock() {
			return stock;
		}
		public void setStock(Integer stock) {
			this.stock = stock;
		}
		public Integer getNoOfReviews() {
			return noOfReviews;
		}
		public void setNoOfReviews(Integer noOfReviews) {
			this.noOfReviews = noOfReviews;
		}

	//CONSTRUCTORS
		public productDto(Long id, String name, double price, String description,String category, double ratings, String seller, Integer stock
			) {
			super();
			this.id = id;
			this.name = name;
			this.price = price;
			this.description = description;
			this.category=category;
			this.ratings = ratings;
			this.seller = seller;
			this.stock = stock;
			
		}
		public productDto() {
			super();
			// TODO Auto-generated constructor stub
		}
		
	
}

package com.aju.ajucart.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
public class productReview {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
	
	@Min(value =1)
	@Max(value =5)
	private Double rating;
	
	private String comment;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public productReview(long id, @Min(1) @Max(5) Double rating, String comment) {
		super();
		this.id = id;
		this.rating = rating;
		this.comment = comment;
	}

	public productReview() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	public product getProduct() {
		return product;
	}

	public void setProduct(product product) {
		this.product = product;
	}

	@ManyToOne()
	@JoinColumn(name ="product_ id")
	@JsonIgnore
	private product product;

}

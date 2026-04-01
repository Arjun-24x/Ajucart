package com.aju.ajucart.entity;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name= "Products")
public class product {
	
//FIELDS	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	public List<productImage> getImages() {
		return images;
	}
	public void setImages(List<productImage> images) {
		this.images = images;
	}
	@Column(nullable=false)
	@NotBlank(message ="Name field is Required")
 	private String name;
	
	@Column(nullable=false)
	@NotNull(message ="price field is Required")
	@PositiveOrZero(message = "value must be zero or greater than zero")
    private double price;
	
	@NotBlank(message ="Description field is Required")
    private String description;
	
	
	private String category;
    
    @NotBlank(message ="Seller field is Required")
    private String seller;
    
	@NotNull(message ="Stock field is Required")
    private Integer stock;
    
    private Integer noOfReviews= 0;
    private double ratings = 0.0;
    
    
    @OneToMany(cascade = CascadeType.ALL , orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<productImage> images;
    
    public List<productReview> getReview() {
		return review;
	}
	public void setReview(List<productReview> review) {
		this.review = review;
	}
	@OneToMany(cascade = CascadeType.ALL , orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<productReview> review;
    
    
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
	public product(Long id, String name, double price, String description,String category, double ratings, String seller, Integer stock, List<String> images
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
		this.images =images.stream().map(url -> new productImage(url, this)).collect(Collectors.toList());
		
	}
	public product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}

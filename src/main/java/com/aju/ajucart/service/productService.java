package com.aju.ajucart.service;

//import java.awt.print.Pageable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.aju.ajucart.dto.imageDto;
import com.aju.ajucart.dto.productDto;
import com.aju.ajucart.dto.productsReviewDto;
import com.aju.ajucart.entity.product;
import com.aju.ajucart.entity.productReview;
import com.aju.ajucart.repository.productRepository;
import com.aju.ajucart.repository.productReviewRepository;
import com.aju.ajucart.spec.productSpecification;

@Service
public class productService {
	  @Autowired
      private static   productRepository productRepository;
	  
	  @Autowired
      private static   productReviewRepository productReviewRepository;
      
      public Map<String , Object> getAllProducts(int page , int size){
    	  Pageable pageable = PageRequest.of(page,size);
    	  Page<product> products = productRepository.findAll(pageable);
    	  List<productDto> productDto = products.stream().map(this::convertToDto).collect(Collectors.toList());
    	  Map<String,Object> response = new HashMap();
    	  products.getContent();
    	  response.put("products", productDto);
    	  response.put("Totalproducts", products.getTotalElements());
    	  
    	  return response;
      }
      
      public productDto convertToDto(product product) {
    	  productDto dto = new productDto();
    	  dto.setId(product.getId());
    	  dto.setName(product.getName());
    	  dto.setPrice(product.getPrice());
    	  dto.setDescription(product.getDescription());
    	  dto.setCategory(product.getCategory());
    	  dto.setSeller(product.getSeller());
    	  dto.setStock(product.getStock());
    	  dto.setNoOfReviews(product.getNoOfReviews());
    	  dto.setRatings(product.getRatings());
    	  
    	
    	List<productsReviewDto> reviewDtos = product.getReview().stream().map(review ->{
    		productsReviewDto reviewDto = new productsReviewDto();
    		  reviewDto.setProductId(review.getId());
    		  reviewDto.setComment(review.getComment());
    		  reviewDto.setRating(review.getRating());
    		  return reviewDto;
    	  }).collect(Collectors.toList());
    	  
    	  dto.setReview(reviewDtos);
    	 
    	  
      List<imageDto> imageDtos = product.getImages().stream().map(image ->{
    	  imageDto imageDto = new imageDto(image.getPublicId());
  		  return imageDto;
  	  }).collect(Collectors.toList());
  	  
  	  dto.setImages(imageDtos);
  	  return dto;
    }
      
      public product getProductById(Long id) {
    	  return productRepository.findById(id).orElseThrow(()->new RuntimeException("product not found in id "+id));
      }
      
      public List<product> searchProducts(String category,Double minprice,Double maxprice,String keyword,Double ratings) {
    	  Specification<product> spec = Specification.where(productSpecification.hasCategory(category))
    			  .and(productSpecification.priceBetween(minprice, maxprice))
    			  .and(productSpecification.hasNameOrDescriptionLike(keyword))
    			  .and(productSpecification.ratingGreaterThan(ratings));
    	  
    	  return productRepository.findAll(spec);
      }

	public static void addReview(productsReviewDto reviewDto) {
          product product =   productRepository.findById(reviewDto.getProductId()).orElseThrow(()->new RuntimeException("product not found" )) ;		
	      
          productReview review = new productReview();
         
          review.setRating(reviewDto.getRating()); 
          review.setComment(reviewDto.getComment());
          review.setProduct(product);
          productReviewRepository.save(review);
	}
}

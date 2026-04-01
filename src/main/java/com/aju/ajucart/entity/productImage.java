package com.aju.ajucart.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class productImage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    
    public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getPublicId() {
		return publicId;
	}
	public void setPublicId(String publicId) {
		this.publicId = publicId;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	private String publicId;
    private String url;


	public productImage(long id, String publicId, String url) {
		super();
		this.id = id;
		this.publicId = publicId;
		this.url = url;
	}
	@ManyToOne()
	@JoinColumn(name ="product_ id")
	private product product;
	public productImage(String url, product product) {
          this.url ="/uploads" + url;
          this.publicId = publicId;
          this.product = product;
	}
	public productImage() {
		super();
		// TODO Auto-generated constructor stub
	}
}

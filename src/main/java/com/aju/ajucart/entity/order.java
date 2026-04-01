package com.aju.ajucart.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class order {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  
  @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
  @JoinColumn(name = "order_id")
  private List<orderItem> orderItems = new ArrayList<orderItem>();
  
  private Double totalItemsAmt;
  private Double taxAmt;
  private Double totalAmt;
  private String status;
  private String referenceId;
public List<orderItem> getOrderItems() {
	return orderItems;
}
public void setOrderItems(List<orderItem> orderItems) {
	this.orderItems = orderItems;
}
public Double getTotalItemsAmt() {
	return totalItemsAmt;
}
public void setTotalItemsAmt(Double totalItemsAmt) {
	this.totalItemsAmt = totalItemsAmt;
}
public Double getTaxAmt() {
	return taxAmt;
}
public void setTaxAmt(Double taxAmt) {
	this.taxAmt = taxAmt;
}
public Double getTotalAmt() {
	return totalAmt;
}
public void setTotalAmt(Double totalAmt) {
	this.totalAmt = totalAmt;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public String getreferenceId() {
	return referenceId;
}
public void setreferenceId(String orderNo) {
	this.referenceId = orderNo;
}
public order(List<orderItem> orderItems, Double totalItemsAmt, Double taxAmt, Double totalAmt, String status,
		String orderNo) {
	super();
	this.orderItems = orderItems;
	this.totalItemsAmt = totalItemsAmt;
	this.taxAmt = taxAmt;
	this.totalAmt = totalAmt;
	this.status = status;
	this.referenceId = orderNo;
}
public order() {
	super();
	// TODO Auto-generated constructor stub
}
}

package com.Mappings.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class CustomerOrder {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false,unique=true,length=40)
	private String orderNumber;
	 
	@ManyToOne(fetch=FetchType.LAZY,optional=false)
	@JoinColumn(name="customer_id" , nullable=false)
	@JsonBackReference("customer-orders")
	private Customer customer;
	
	@OneToMany(mappedBy="order", cascade=CascadeType.ALL,orphanRemoval=true)
	@JsonManagedReference("order-items")
	private List<OrderItem> items=new ArrayList<>();	 
	
	public CustomerOrder() {}
	
	public CustomerOrder(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	
	public void addItem(OrderItem item) {
		items.add(item);
		item.setOrder(this);
	}
	 
	public void removeItem(OrderItem item) {
		items.remove(item);
		item.setOrder(null);
	}
	 
	public CustomerOrder(Long id, String orderNumber, Customer customer, List<OrderItem> items) {
		this.id = id;
		this.orderNumber = orderNumber;
		this.customer = customer;
		this.items = items;
	}
	
	public Long getId() {
		return id;
	}
	 
	public String getOrderNumber() {
		return orderNumber;
	}
	 
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	 
	public Customer getCustomer() {
		return customer;
	}
	 
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	 
	public List<OrderItem> getItems() {
		return items;
	} 
	 
	public void setItems(List<OrderItem> items) {
		this.items = items;
	}
	 
}

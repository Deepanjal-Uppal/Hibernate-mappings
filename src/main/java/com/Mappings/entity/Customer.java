package com.Mappings.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "customers")
public class Customer {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	@Column(nullable = false)
	private String name;
	
	@Email
	@Column(nullable = false, unique = true)
	private String email;
	
	@Embedded //Columns of Address live in customers table
	private Address address;
	
	@OneToMany(mappedBy="customer", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<CustomerOrder> orders = new ArrayList<>();
	
	public Customer() {}

	public Customer(Long id, @NotBlank String name, @Email String email, Address address, List<CustomerOrder> orders) {
		this.name = name;
		this.email = email;
		this.address = address;
		this.orders = orders;
	}
	
	//Helper methods to maintain both sides of association
	
	public void setId(Long id) {
		this.id = id;
	}

	public void setOrders(List<CustomerOrder> orders) {
		this.orders = orders;
	}

	public void addOrder(CustomerOrder order) {
		orders.add(order);
		order.setCustomer(this);
	}
	
	public void removeOrder(CustomerOrder order) {
		orders.remove(order);
		order.setCustomer(null);
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public List<CustomerOrder> getOrders() {
		return orders;
	}
	
	

}

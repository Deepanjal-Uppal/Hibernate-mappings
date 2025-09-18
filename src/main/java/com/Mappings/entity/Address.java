package com.Mappings.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
	
	@Column(name = "addr_line1", length = 100)
	private String line1;
	
	@Column(name = "addr_city", length = 50)
	private String city;
	
	@Column(name= "addr_state", length = 50)
	private String state;
	
	@Column(name = "addr_zip", length = 12)
	private String zip;
	
	public Address() {}

	public Address(String line1, String city, String state, String zip) {
		this.line1 = line1;
		this.city = city;
		this.state = state;
		this.zip = zip;
	}

	public String getLine1() {
		return line1;
	}

	public void setLine1(String line1) {
		this.line1 = line1;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	};
	
	

}

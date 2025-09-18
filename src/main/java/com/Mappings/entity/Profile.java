package com.Mappings.entity;



 
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
 
@Entity
@Table(name ="profile")
public class Profile {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	private String fullName;
	
	@NotBlank
	private String phone;
	
	/**
	 * Owning side of @OneToOne:
	 * - @JoinColumn creates a user_id foreign key column in profiles table
	 * - unique = true ensures a strict 1:1 mapping(no two records can link to the same User).
	 */
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	@JsonBackReference("user_profile") // Child (back) side for JSON to break cycles
	private User user;
	
	public Profile() {
		
	}
 
	
	public Profile(Long id, @NotBlank String fullName, @NotBlank String phone, User user) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.phone = phone;
		this.user = user;
	}
 
	public Long getId() {
		return id;
	}
 
	public void setId(Long id) {
		this.id = id;
	}
 
	public String getFullName() {
		return fullName;
	}
 
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
 
	public String getPhone() {
		return phone;
	}
 
	public void setPhone(String phone) {
		this.phone = phone;
	}
 
	public User getUser() {
		return user;
	}
 
	public void setUser(User user) {
		this.user = user;
	}
	
	
}
 
  
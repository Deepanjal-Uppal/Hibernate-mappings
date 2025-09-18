package com.Mappings.entity;
import java.time.Instant;

 
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
 
@Entity
@Table(name = "user_table")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; //Surrogate key, never set it from create DTOs
	
	@NotBlank
	@Column(nullable = false, unique = true, length =50)
	private String userName;
	
	@Email
	@Column(nullable = false, unique = true)
	private String email;
	
	/**
	 * One-to-one with profile:
	 * - mappedBy- "user" indicates this side is the inverse (non-owning) side.
	 * - The owning side is Profile where the foreign key (user_id) actually lives
	 * - tells JPA that the foreign key is managed on the other side.
	 * - cascade = ALL persists/updates/removes Profile when we do so on User.
	 * - orphanRemoval - true removes Profile row if it's de-referenced from user.
	 */
	
	
	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	@JsonManagedReference("user_profile") //Parent(managed) side for JSON to prevent recursion
	private Profile profile;
	
	@CreationTimestamp //Hibernate specific: set when row is created
	@Column(nullable = false, updatable = false)
	private Instant createdAt;
	
	@UpdateTimestamp
	private Instant updatedAt;
 
	public User() {
	
	}
 
	public User(String userName, String email) {
		this.userName = userName;
		this.email = email;
	}
	
	public void setProfile(Profile profile) {
		this.profile = profile;
		if(profile != null) {
			profile.setUser(this);
		}
	}
	
	public Long getId() {
		return id;
	}
 
	public void setId(Long id) {
		this.id = id;
	}
 
	public String getUserName() {
		return userName;
	}
 
	public void setUserName(String userName) {
		this.userName = userName;
	}
 
	public String getEmail() {
		return email;
	}
 
	public void setEmail(String email) {
		this.email = email;
	}
 
	public Instant getCreatedAt() {
		return createdAt;
	}
 
	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
 
	public Instant getUpdatedAt() {
		return updatedAt;
	}
 
	public void setUpdatedAt(Instant updatedAt) {
		this.updatedAt = updatedAt;
	}
 
	public Profile getProfile() {
		return profile;
	}
	
	
}
   
package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity                     // Marks this class as DB table
@Table(name = "users")      // Table name in DB
public class User {

    @Id                     // Primary key
    @GeneratedValue         // Auto increment
    private Long id;

    @Column(unique = true)  // Email must be unique
    private String email;

    private String role;    // ROLE_ADMIN / ROLE_USER
    
    

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

    // getters & setters
    
    
}

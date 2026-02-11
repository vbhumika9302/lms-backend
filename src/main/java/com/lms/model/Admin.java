package com.lms.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;


import com.lms.modelType.Role;
import com.lms.modelType.Status;

import lombok.Data;

@Data
public class Admin {

    @Id
    private String id;

	private String name;

    private String email;

    private String password;

    private Role role; // ADMIN
    
    private Status status;

    private boolean emailVerified;

    private boolean active; // can disable admin access

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    
    public Admin() {
    	super();
    }
    
    public Admin(String id, String name, String email, String password, Role role,Status status, boolean emailVerified,
			boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.emailVerified = emailVerified;
		this.active = active;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}
    
    public String getId() {
    	return id;
    }
    
    public void setId(String id) {
    	this.id = id;
    }
    
    public String getName() {
    	return name;
    }
    
    public void setName(String name) {
    	this.name=name;
    }
    
    public String getEmail() {
    	return email;
    }
    public void setEmail(String email) {
    	this.email = email;
    }
    public String getPassword() {
    	return password;
    }
    public void setPassword(String password) {
    	this.password = password;
    }
    public Role getRole() {
    	return role;
    }
    public void setRole(Role role) {
    	this.role = role;
    }
    public boolean isEmailVerified() {
    	return emailVerified;
    }
    public void setEmailVerified(boolean emailVerified) {
    	this.emailVerified = emailVerified;
    }
    public boolean isActive() {
    	return active;
    }
    public void setActive(boolean active) {
    	this.active = active;
    }
    public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
    
}

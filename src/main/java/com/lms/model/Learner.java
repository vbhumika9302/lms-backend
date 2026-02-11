package com.lms.model;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import com.lms.modelType.Role;
import com.lms.modelType.Status;

import lombok.Data;

@Data
public class Learner {

	@Id
	private String id;

	private String name;

	private String email;

	private String password;

	private String mobileNo;

	private Role role;

	private boolean emailVerified;
	
	private Status status;

	private String collegeName;

	private String educationQualification;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	public Learner() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Learner(String id, String name, String email, String password, String mobileNo,
            Role role, boolean emailVerified, Status status,
            String collegeName, String educationQualification,
            LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();

 this.id = id;
 this.name = name;
 this.email = email;
 this.password = password;
 this.mobileNo = mobileNo;
 this.role = role;
 this.emailVerified = emailVerified;
 this.status = status;
 this.collegeName = collegeName;
 this.educationQualification = educationQualification;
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
		this.name = name;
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

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public Status getStatus() {
		return status;
	}
	
	public void setStatus(Status status) {
		this.status = status;
	}
	
	public boolean isEmailVerified() {
		return emailVerified;
	}

	public void setEmailVerified(boolean emailVerified) {
		this.emailVerified = emailVerified;
	}

	public String getCollegeName() {
		return collegeName;
	}

	
	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getEducationQualification() {
		return educationQualification;
	}

	public void setEducationQualification(String educationQualification) {
		this.educationQualification = educationQualification;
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

}

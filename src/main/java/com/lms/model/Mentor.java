package com.lms.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;

import com.lms.modelType.Role;
import com.lms.modelType.Status;

import lombok.Data;

@Data
public class Mentor {
	
	@Id
	private String id;

    private String name;

    private String email;

    private String password;

    private String mobileNo;

    private Role role; // MENTOR

    private Status status;
    
    private boolean emailVerified;

    private String qualification;

    private List<String> skills;

    private int experienceYears;

    private String currentCompany;

    private String bio;

    private boolean approved; // admin approval

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    
    public Mentor() {
    	super();
		// TODO Auto-generated constructor stub
	}

	public Mentor(String id, String name, String email, String password, String mobileNo, Role role, Status status,
			boolean emailVerified, String qualification, List<String> skills, int experienceYears,
			String currentCompany, String bio, boolean approved, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.mobileNo = mobileNo;
		this.role = role;
		this.status = status;
		this.emailVerified = emailVerified;
		this.qualification = qualification;
		this.skills = skills;
		this.experienceYears = experienceYears;
		this.currentCompany = currentCompany;
		this.bio = bio;
		this.approved = approved;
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

	public String getCurrentCompany() {
		return currentCompany;
	}

	public void setCurrentCompany(String currentCompany) {
		this.currentCompany = currentCompany;
	}

	public int getExperienceYears() {
		return experienceYears;
	}

	public void setExperienceYears(int experienceYears) {
		this.experienceYears = experienceYears;
	}
	
	public List<String> getSkills() {
		return skills;
	}
	
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	
	public String getBio() {
		return bio;
	}
	
	public void setBio(String bio) {
		this.bio= bio;
	}
	
	public boolean getApproved() {
		return approved;
	}

	public void setApproved(boolean approved) {
		this.approved = approved;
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

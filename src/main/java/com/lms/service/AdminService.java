package com.lms.service;

import org.springframework.data.domain.Page;

import com.lms.model.Admin;
import com.lms.modelType.Status;
import com.lms.requestDTO.CreateAdminRequestDTO;
import com.lms.requestDTO.UpdateAdminRequestDTO;
import com.lms.responseDTO.AdminResponseDTO;

public interface AdminService {

//    void registerAdmin(Admin admin);
//    Admin login(String email, String password);
    AdminResponseDTO getAdminById(String adminId);
//    void deleteAdmin(String adminId);
	void createAdmin(CreateAdminRequestDTO request);
	void updateAdminById(String adminId, UpdateAdminRequestDTO request);
	void deleteAdminById(String adminId);

//	Page<Admin> getAllAdmins(String search, Status status, int page, int size);
	Page<Admin> getAllAdmins(String search, Boolean emailVerified, Status status, int page, int size);
}

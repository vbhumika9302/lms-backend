package com.lms.serviceImpl;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lms.model.Admin;
import com.lms.modelType.Role;
import com.lms.modelType.Status;
import com.lms.repository.AdminRepository;
import com.lms.requestDTO.CreateAdminRequestDTO;
import com.lms.requestDTO.UpdateAdminRequestDTO;
import com.lms.responseDTO.AdminResponseDTO;
import com.lms.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepo;

    public AdminServiceImpl(AdminRepository adminRepo) {
        this.adminRepo = adminRepo;
    }

    // ===============================
    // CREATE ADMIN
    // ===============================
    @Override
    public void createAdmin(CreateAdminRequestDTO request) {

        if (adminRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already registered");
        }

        Admin admin = new Admin();
        admin.setName(request.getName());
        admin.setEmail(request.getEmail());
        admin.setPassword(request.getPassword());
        admin.setRole(Role.ADMIN);
        admin.setStatus(Status.ACTIVE);

        admin.setCreatedAt(LocalDateTime.now());
        admin.setUpdatedAt(LocalDateTime.now());

        adminRepo.save(admin);
    }

    // ===============================
    // UPDATE ADMIN
    // ===============================
    @Override
    public void updateAdminById(String adminId, UpdateAdminRequestDTO request) {

        Admin admin = adminRepo.findById(adminId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Admin not found"));

        if (request.getName() != null) admin.setName(request.getName());
//        if (request.getMobileNo() != null) admin.setMobileNo(request.getMobileNo());
        if (request.getPassword() != null) admin.setPassword(request.getPassword());

        admin.setUpdatedAt(LocalDateTime.now());

        adminRepo.save(admin);
    }

    // ===============================
    // GET ADMIN BY ID
    // ===============================
    @Override
    public AdminResponseDTO getAdminById(String adminId) {

        Admin admin = adminRepo.findById(adminId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Admin not found"));

        return mapToDTO(admin);
    }

    // ===============================
    // DELETE ADMIN
    // ===============================
    @Override
    public void deleteAdminById(String adminId) {

        Admin admin = adminRepo.findById(adminId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Admin not found"));

        adminRepo.delete(admin);
    }

    // ===============================
    // GET ALL ADMINS (PAGINATION + FILTER)
    // ===============================
    @Override
   	public Page<Admin> getAllAdmins(
   	        String search,
   	        Boolean emailVerified,
   	        Status status,
   	        int page,
   	        int size) {

   	    Pageable pageable = PageRequest.of(
   	            page,
   	            size,
   	            Sort.by("createdAt").descending()
   	    );

   	    String searchValue = (search == null || search.isBlank()) ? "" : search;

   	    // Handle optional filters
   	    Boolean[] emailVerifiedFilter =
   	            emailVerified == null ? new Boolean[]{true, false} : new Boolean[]{emailVerified};

   	    Status[] statusFilter =
   	            status == null ? Status.values() : new Status[]{status};

   	    return adminRepo.searchAdmins(
   	            searchValue,
   	            emailVerifiedFilter,
   	            statusFilter,
   	            pageable
   	    );
    }

    // ===============================
    // MAP TO RESPONSE DTO
    // ===============================
    private AdminResponseDTO mapToDTO(Admin admin) {

        AdminResponseDTO dto = new AdminResponseDTO();
        dto.setId(admin.getId());
        dto.setName(admin.getName());
        dto.setEmail(admin.getEmail());
//      dto.setMobileNo(admin.getMobileNo());
        dto.setRole(admin.getRole());
        dto.setStatus(admin.getStatus());
        dto.setCreatedAt(admin.getCreatedAt());
        dto.setUpdatedAt(admin.getUpdatedAt());

        return dto;
    }

	
}

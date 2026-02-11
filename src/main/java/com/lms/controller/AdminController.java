package com.lms.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.lms.model.Admin;
import com.lms.modelType.Status;
import com.lms.requestDTO.CreateAdminRequestDTO;
import com.lms.requestDTO.UpdateAdminRequestDTO;
import com.lms.responseDTO.AdminResponseDTO;
import com.lms.service.AdminService;

@RestController
@RequestMapping("/admin/v1.0/")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ===============================
    // REGISTER ADMIN
    // ===============================
    @PostMapping("/registerAdmin")
    public ResponseEntity<String> registerAdmin(
            @RequestBody CreateAdminRequestDTO request) {

        adminService.createAdmin(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Admin registered successfully");
    }

    // ===============================
    // UPDATE ADMIN By ID
    // ===============================
    @PutMapping("/{adminId}")
    public ResponseEntity<String> updateAdmin(
            @PathVariable String adminId,
            @RequestBody UpdateAdminRequestDTO request) {

        adminService.updateAdminById(adminId, request);
        return ResponseEntity.ok("Admin updated successfully");
    }

    // ===============================
    // GET ADMIN BY ID
    // ===============================
    @GetMapping("/{adminId}")
    public ResponseEntity<AdminResponseDTO> getAdminById(
            @PathVariable String adminId) {

        return ResponseEntity.ok(
                adminService.getAdminById(adminId)
        );
    }

    // ===============================
    // DELETE ADMIN
    // ===============================
    @DeleteMapping("/{adminId}")
    public ResponseEntity<String> deleteAdmin(
            @PathVariable String adminId) {

        adminService.deleteAdminById(adminId);
        return ResponseEntity.ok("Admin deleted successfully");
    }

    // ===============================
    // GET ALL ADMINS
    // ===============================
    @GetMapping
    public ResponseEntity<Page<Admin>> getAllAdmins(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) Boolean emailVerified,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

//        Status statusEnum = null;
//
//        if (status != null) {
//            try {
//                statusEnum = Status.valueOf(status.toUpperCase());
//            } catch (IllegalArgumentException e) {
//                throw new ResponseStatusException(
//                        HttpStatus.BAD_REQUEST,
//                        "Invalid status value. Allowed: ACTIVE, INACTIVE, SUSPENDED"
//                );
//            }
//        }
        return ResponseEntity.ok(
                adminService.getAllAdmins(
                		search,
                        emailVerified,
                        status,
                        page,
                        size
                )
        );

    }
}

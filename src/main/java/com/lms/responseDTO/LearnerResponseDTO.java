package com.lms.responseDTO;

import java.time.LocalDateTime;

import com.lms.modelType.Role;
import com.lms.modelType.Status;

import lombok.Data;

@Data
public class LearnerResponseDTO {

    private String id;
    private String name;
    private String email;
    private String mobileNo;
    private Role role;
    private Status status;
    private boolean emailVerified;
    private String collegeName;
    private String educationQualification;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
	
}

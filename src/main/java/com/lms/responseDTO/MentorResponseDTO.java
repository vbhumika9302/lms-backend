package com.lms.responseDTO;

import java.time.LocalDateTime;
import java.util.List;

import com.lms.modelType.Role;

import lombok.Data;

@Data
public class MentorResponseDTO {

    private String id;
    private String name;
    private String email;
    private String mobileNo;
    private Role role;
    private boolean emailVerified;
    private boolean approved;

    private String qualification;
    private List<String> skills;
    private int experienceYears;
    private String currentCompany;
    private String bio;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

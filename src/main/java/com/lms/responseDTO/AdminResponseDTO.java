package com.lms.responseDTO;

import java.time.LocalDateTime;

import com.lms.modelType.Role;
import com.lms.modelType.Status;

import lombok.Data;

@Data
public class AdminResponseDTO {

    private String id;

    private String name;

    private String email;

    private String mobileNo;

    private Role role;

    private Status status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}

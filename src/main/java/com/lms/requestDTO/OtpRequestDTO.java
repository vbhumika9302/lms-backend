package com.lms.requestDTO;

import com.lms.modelType.Role;

import lombok.Data;
@Data
public class OtpRequestDTO {

    private String email;
    private String otp;
    private Role role;

    // getters & setters
}

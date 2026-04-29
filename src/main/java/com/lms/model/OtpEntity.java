package com.lms.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

import lombok.Data;


@Data
public class OtpEntity {

    @Id
    private String id;

    private String email;

    private String otp;

    private LocalDateTime expiryTime;

    private boolean isUsed;

    private LocalDateTime createdAt;

    public OtpEntity() {
        this.createdAt = LocalDateTime.now();
        this.isUsed = false;
    }

    // getters & setters
}

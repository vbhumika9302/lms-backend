package com.lms.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.lms.model.OtpEntity;

public interface OtpRepository extends MongoRepository<OtpEntity, String> {

    // Get latest OTP
    Optional<OtpEntity> findTopByEmailOrderByCreatedAtDesc(String email);

    // Delete old OTPs
    long deleteByEmail(String email);
}
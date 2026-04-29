package com.lms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.requestDTO.LoginRequestDTO;
import com.lms.requestDTO.OtpRequestDTO;
import com.lms.requestDTO.SignupRequestDTO;
import com.lms.responseDTO.ApiResponseDTO;
import com.lms.responseDTO.LoginResponseDTO;
import com.lms.responseDTO.SignupResponseDTO;
import com.lms.service.AuthenticationService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Authentication", description = "APIs for user login and authentication")
@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authService;

    public AuthenticationController(AuthenticationService authService) {
        this.authService = authService;
    }

    // ✅ SIGNUP API (ADD THIS)
    @PostMapping("/v1.0/signup")
    public ResponseEntity<ApiResponseDTO<SignupResponseDTO>> signup(
            @RequestBody @Valid SignupRequestDTO request) {

        return ResponseEntity.ok(
                new ApiResponseDTO<>(
                        "Signup successful",
                        200,
                        authService.signup(request)
                )
        );
    }

    // ✅ LOGIN
    @PostMapping("/v1.0/login")
    public ResponseEntity<ApiResponseDTO<LoginResponseDTO>> login(
            @RequestBody @Valid LoginRequestDTO request) {

        return ResponseEntity.ok(
                new ApiResponseDTO<>(
                        "Login successful",
                        200,
                        authService.userLogin(request)
                )
        );
    }

    // ✅ VERIFY OTP
    @PostMapping("/v1.0/verify-otp")
    public ResponseEntity<ApiResponseDTO<String>> verifyOtp(
            @RequestBody @Valid OtpRequestDTO request) {

        return ResponseEntity.ok(
                new ApiResponseDTO<>(
                        "OTP verified successfully",
                        200,
                        authService.verifyOtp(request)
                )
        );
    }
}
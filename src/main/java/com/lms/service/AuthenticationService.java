package com.lms.service;

import com.lms.requestDTO.LoginRequestDTO;
import com.lms.requestDTO.OtpRequestDTO;
import com.lms.requestDTO.SignupRequestDTO;
import com.lms.responseDTO.LoginResponseDTO;
import com.lms.responseDTO.SignupResponseDTO;

import jakarta.validation.Valid;

public interface AuthenticationService {

	LoginResponseDTO userLogin(LoginRequestDTO loginReq);

	String verifyOtp(OtpRequestDTO request);

	 SignupResponseDTO signup(SignupRequestDTO request);
}
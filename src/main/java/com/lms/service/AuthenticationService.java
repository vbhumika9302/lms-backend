package com.lms.service;

import com.lms.requestDTO.LoginRequestDTO;
import com.lms.responseDTO.LoginResponseDTO;

public interface AuthenticationService {

	LoginResponseDTO userLogin(LoginRequestDTO loginReq);

}
package com.lms.serviceImpl;



import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.lms.LmsBackendApplication;
import com.lms.model.Admin;
import com.lms.model.Learner;
import com.lms.model.Mentor;
import com.lms.modelType.Role;
import com.lms.repository.AdminRepository;
import com.lms.repository.LearnerRepository;
import com.lms.repository.MentorRepository;
import com.lms.requestDTO.LoginRequestDTO;
import com.lms.responseDTO.LoginResponseDTO;
import com.lms.service.AuthenticationService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final LmsBackendApplication lmsBackendApplication;

    private final LearnerRepository learnerRepo;
    private final MentorRepository mentorRepo;
    
    private final AdminRepository adminRepo;

    public AuthenticationServiceImpl(LearnerRepository learnerRepo, MentorRepository mentorRepo, AdminRepository adminRepo, LmsBackendApplication lmsBackendApplication) {
        this.learnerRepo = learnerRepo;
        this.mentorRepo = mentorRepo;
        this.adminRepo = adminRepo;
        this.lmsBackendApplication = lmsBackendApplication;
    }

    @Override
    public LoginResponseDTO userLogin(LoginRequestDTO loginReq) {

        if (loginReq.getRole() == Role.LEARNER) {
            return loginLearner(loginReq);
        }

        if (loginReq.getRole() == Role.MENTOR) {
            return loginMentor(loginReq);
        }
        if (loginReq.getRole() == Role.ADMIN) {
        	return loginAdmin(loginReq);
        }

        throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid role"
        );
    }

    

	// ================= LEARNER LOGIN =================
    private LoginResponseDTO loginLearner(LoginRequestDTO loginReq) {

        Learner learner = learnerRepo.findByEmail(loginReq.getEmail()).orElseThrow(() -> invalid());

        if (!learner.isEmailVerified()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Please verify your email before login");
        }

        if (!loginReq.getPassword().equals(learner.getPassword())) { 
        	throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"); 
        	}

        return new LoginResponseDTO(
                learner.getId(),
                learner.getName(),
                learner.getRole(),
                "Learner Login successful"
        );
    }

    // ================= MENTOR LOGIN =================
    private LoginResponseDTO loginMentor(LoginRequestDTO loginReq) {

        Mentor mentor = mentorRepo.findByEmail(loginReq.getEmail()).orElseThrow(() -> invalid());

        if (!mentor.getApproved()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Mentor approval pending");
        }

        if (!loginReq.getPassword().equals(mentor.getPassword())) { 
        	throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"); 
        	}

        return new LoginResponseDTO(
                mentor.getId(),
                mentor.getName(),
                mentor.getRole(),
                "Mentor Login successful"
        );
    }
    
 // ================= ADMIN LOGIN =================
    private LoginResponseDTO loginAdmin(LoginRequestDTO loginReq) {

    	Admin admin = adminRepo.findByEmail(loginReq.getEmail()).orElseThrow(()-> invalid());

    	if(!admin.isActive()) {
    		throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Please Active");
    	}
    	   if (!loginReq.getPassword().equals(admin.getPassword())) { 
           	throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"); 
           	}
    	   return new LoginResponseDTO(
                   admin.getId(),
                   admin.getName(),
                   admin.getRole(),
                   "Admin Login successful"
           );
	}

    private ResponseStatusException invalid() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
    }
}
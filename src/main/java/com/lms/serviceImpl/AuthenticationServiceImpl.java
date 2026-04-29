package com.lms.serviceImpl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lms.model.Admin;
import com.lms.model.Learner;
import com.lms.model.Mentor;
import com.lms.model.OtpEntity;
import com.lms.modelType.Role;
import com.lms.repository.AdminRepository;
import com.lms.repository.LearnerRepository;
import com.lms.repository.MentorRepository;
import com.lms.repository.OtpRepository;
import com.lms.requestDTO.LoginRequestDTO;
import com.lms.requestDTO.OtpRequestDTO;
import com.lms.requestDTO.SignupRequestDTO;
import com.lms.responseDTO.LoginResponseDTO;
import com.lms.responseDTO.SignupResponseDTO;
import com.lms.service.AuthenticationService;
import com.lms.service.EmailService;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final LearnerRepository learnerRepo;
    private final MentorRepository mentorRepo;
    private final AdminRepository adminRepo;
    private final OtpRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public AuthenticationServiceImpl(
            LearnerRepository learnerRepo,
            MentorRepository mentorRepo,
            AdminRepository adminRepo,
            OtpRepository otpRepository,
            PasswordEncoder passwordEncoder,
            EmailService emailService) {

        this.learnerRepo = learnerRepo;
        this.mentorRepo = mentorRepo;
        this.adminRepo = adminRepo;
        this.otpRepository = otpRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    // ================= LOGIN =================
    @Override
    public LoginResponseDTO userLogin(LoginRequestDTO loginReq) {

        if (loginReq.getRole() == Role.LEARNER) {
            return loginLearner(loginReq);
        } else if (loginReq.getRole() == Role.MENTOR) {
            return loginMentor(loginReq);
        } else if (loginReq.getRole() == Role.ADMIN) {
            return loginAdmin(loginReq);
        }

        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid role");
    }

    private LoginResponseDTO loginLearner(LoginRequestDTO req) {

        Learner learner = learnerRepo.findByEmail(req.getEmail())
                .orElseThrow(this::invalid);

        if (!learner.isEmailVerified()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Email not verified");
        }

        if (!passwordEncoder.matches(req.getPassword(), learner.getPassword())) {
            throw invalid();
        }

        return new LoginResponseDTO(
                learner.getId(),
                learner.getName(),
                learner.getRole(),
                "dummy-token"
        );
    }

    private LoginResponseDTO loginMentor(LoginRequestDTO req) {

        Mentor mentor = mentorRepo.findByEmail(req.getEmail())
                .orElseThrow(this::invalid);

        if (!mentor.isEmailVerified()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Verify your email first");
        }

        if (!mentor.getApproved()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Mentor approval pending");
        }

        if (!passwordEncoder.matches(req.getPassword(), mentor.getPassword())) {
            throw invalid();
        }

        return new LoginResponseDTO(
                mentor.getId(),
                mentor.getName(),
                mentor.getRole(),
                "dummy-token"
        );
    }

    private LoginResponseDTO loginAdmin(LoginRequestDTO req) {

        Admin admin = adminRepo.findByEmail(req.getEmail())
                .orElseThrow(this::invalid);

        if (!admin.isEmailVerified()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Verify your email first");
        }

        if (!admin.isActive()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Admin not active");
        }

        if (!passwordEncoder.matches(req.getPassword(), admin.getPassword())) {
            throw invalid();
        }

        return new LoginResponseDTO(
                admin.getId(),
                admin.getName(),
                admin.getRole(),
                "dummy-token"
        );
    }

    // ================= SIGNUP =================
    @Override
    public SignupResponseDTO signup(SignupRequestDTO request) {

        String email = request.getEmail();

        // 🔥 Check duplicate email across all roles
        if (learnerRepo.findByEmail(email).isPresent() ||
            mentorRepo.findByEmail(email).isPresent() ||
            adminRepo.findByEmail(email).isPresent()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        }

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);
        String userId;

        if (request.getRole() == Role.LEARNER) {

            Learner learner = new Learner();
            learner.setName(request.getName());
            learner.setEmail(email);
            learner.setPassword(passwordEncoder.encode(request.getPassword()));
            learner.setRole(Role.LEARNER);
            learner.setEmailVerified(false);

            userId = learnerRepo.save(learner).getId();

        } else if (request.getRole() == Role.MENTOR) {

            Mentor mentor = new Mentor();
            mentor.setName(request.getName());
            mentor.setEmail(email);
            mentor.setPassword(passwordEncoder.encode(request.getPassword()));
            mentor.setRole(Role.MENTOR);
            mentor.setEmailVerified(false);
            mentor.setApproved(false);

            userId = mentorRepo.save(mentor).getId();

        } else if (request.getRole() == Role.ADMIN) {

            Admin admin = new Admin();
            admin.setName(request.getName());
            admin.setEmail(email);
            admin.setPassword(passwordEncoder.encode(request.getPassword()));
            admin.setRole(Role.ADMIN);
            admin.setEmailVerified(false);
            admin.setActive(true);

            userId = adminRepo.save(admin).getId();

        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role");
        }

        // 🔥 Delete old OTP
        otpRepository.deleteByEmail(email);

        // 🔥 Save new OTP
        OtpEntity otpEntity = new OtpEntity();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setCreatedAt(LocalDateTime.now());
        otpEntity.setUsed(false);

        otpRepository.save(otpEntity);

     // 🔥 SEND EMAIL HERE (IMPORTANT FIX)
     emailService.sendOtpEmail(email, otp);

     // TEMP DEBUG
     System.out.println("OTP for " + email + " : " + otp);
     

     return new SignupResponseDTO(userId, email, "OTP sent to email");
    }

    // ================= VERIFY OTP =================
    @Override
    public String verifyOtp(OtpRequestDTO request) {

        OtpEntity otpData = otpRepository
                .findTopByEmailOrderByCreatedAtDesc(request.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "OTP not found"));

        if (otpData.isUsed()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "OTP already used");
        }

        // 🔥 Expiry check (5 mins)
        if (otpData.getCreatedAt().plusMinutes(5).isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "OTP expired");
        }

        if (!otpData.getOtp().equals(request.getOtp())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid OTP");
        }

        otpData.setUsed(true);
        otpRepository.save(otpData);

        // Activate user
        if (request.getRole() == Role.LEARNER) {
            Learner user = learnerRepo.findByEmail(request.getEmail()).orElseThrow();
            user.setEmailVerified(true);
            learnerRepo.save(user);

        } else if (request.getRole() == Role.MENTOR) {
            Mentor user = mentorRepo.findByEmail(request.getEmail()).orElseThrow();
            user.setEmailVerified(true);
            mentorRepo.save(user);

        } else if (request.getRole() == Role.ADMIN) {
            Admin user = adminRepo.findByEmail(request.getEmail()).orElseThrow();
            user.setEmailVerified(true);
            adminRepo.save(user);
        }

        return "Email verified successfully";
    }

    // ================= COMMON =================
    private ResponseStatusException invalid() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
    }
}
package com.lms.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.lms.model.Admin;
import com.lms.model.Learner;
import com.lms.model.Mentor;
import com.lms.modelType.Role;
import com.lms.repository.AdminRepository;
import com.lms.repository.LearnerRepository;
import com.lms.repository.MentorRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	private final LearnerRepository learnerRepo;
	private final MentorRepository mentorRepo;
	private final AdminRepository adminRepo;

	public CustomUserDetailsService(LearnerRepository learnerRepo, MentorRepository mentorRepo,
			AdminRepository adminRepo) {
		this.adminRepo = adminRepo;
		this.learnerRepo = learnerRepo;
		this.mentorRepo = mentorRepo;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		if (learnerRepo.existsByEmail(email)) {
			Learner learner = learnerRepo.findByEmail(email).get();
			return new CustomUserDetails(learner.getId(), learner.getEmail(), learner.getPassword(), Role.LEARNER);
		}
		if (mentorRepo.existsByEmail(email)) {
			Mentor mentor = mentorRepo.findByEmail(email).get();
			return new CustomUserDetails(mentor.getId(), mentor.getEmail(), mentor.getPassword(), Role.MENTOR);
		}
		if (adminRepo.existsByEmail(email)) {
			Admin admin = adminRepo.findByEmail(email).get();
			return new CustomUserDetails(admin.getId(), admin.getEmail(), admin.getPassword(), Role.ADMIN);
		}
		throw new UsernameNotFoundException("User not found");
	}
}

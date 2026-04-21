package com.lms.serviceImpl;


import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lms.exceptions.DuplicateResourceException;
import com.lms.exceptions.ResourceNotFoundException;
import com.lms.model.Learner;
import com.lms.modelType.Role;
import com.lms.modelType.Status;
import com.lms.repository.LearnerRepository;
import com.lms.requestDTO.CreateLearnerRequestDTO;
import com.lms.requestDTO.UpdateLearnerRequestDTO;
import com.lms.responseDTO.LearnerResponseDTO;
import com.lms.service.LearnerService;


import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
@Service
public class LearnerServiceImpl implements LearnerService{
	
	private LearnerRepository learnerRepo;
	private PasswordEncoder passwordEncoder;

	public LearnerServiceImpl(LearnerRepository learnerRepo,
	                          PasswordEncoder passwordEncoder) {
	    this.learnerRepo = learnerRepo;
	    this.passwordEncoder = passwordEncoder;
	}


	@Override
	public void createLearner(CreateLearnerRequestDTO request) {
		
		if(learnerRepo.findByEmail(request.getEmail()).isPresent()) {
			throw new DuplicateResourceException("Email already registered");
		}
		
		Learner learner = new Learner();
		learner.setName(request.getName());
		learner.setEmail(request.getEmail());
		learner.setPassword(passwordEncoder.encode(request.getPassword()));
		learner.setMobileNo(request.getMobileNo());
        learner.setCollegeName(request.getCollegeName());
        learner.setEducationQualification(request.getEducationQualification());

        learner.setRole(Role.LEARNER);
        learner.setEmailVerified(false);
        learner.setStatus(Status.ACTIVE); 
        learner.setCreatedAt(LocalDateTime.now());
        learner.setUpdatedAt(LocalDateTime.now());

        learnerRepo.save(learner);
		
	}

	
	@Override
    public void updateLearnerById(String learnerId, UpdateLearnerRequestDTO request) {

        Learner learner = learnerRepo.findById(learnerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Learner not found"));

        // Update only if value is present
        if (request.getName() != null) {
            learner.setName(request.getName());
        }

        if (request.getMobileNo() != null) {
            learner.setMobileNo(request.getMobileNo());
        }

        if (request.getCollegeName() != null) {
            learner.setCollegeName(request.getCollegeName());
        }

        if (request.getStatus() != null) {
            learner.setStatus(request.getStatus());
        }
        
        if (request.getEducationQualification() != null) {
            learner.setEducationQualification(request.getEducationQualification());
        }

        learner.setUpdatedAt(LocalDateTime.now());

        learnerRepo.save(learner);
    }
	
	@Override
	public LearnerResponseDTO getLearnerById(String learnerId) {

	    Learner learner = learnerRepo.findById(learnerId)
	            .orElseThrow(() -> new ResourceNotFoundException("Learner not found"));

	    LearnerResponseDTO response = new LearnerResponseDTO();
	    response.setId(learner.getId());
	    response.setName(learner.getName());
	    response.setEmail(learner.getEmail());
	    response.setMobileNo(learner.getMobileNo());
	    response.setRole(learner.getRole());
	    response.setStatus(learner.getStatus());
	    response.setEmailVerified(learner.isEmailVerified());
	    response.setCollegeName(learner.getCollegeName());
	    response.setEducationQualification(learner.getEducationQualification());
	    response.setCreatedAt(learner.getCreatedAt());
	    response.setUpdatedAt(learner.getUpdatedAt());

	    return response;
	}

	@Override
	public void deleteLearnerById(String learnerId) {

	    Learner learner = learnerRepo.findById(learnerId)
	            .orElseThrow(() -> new ResourceNotFoundException("Learner not found"));

	    learnerRepo.delete(learner);
	}

	@Override
	public Page<Learner> getAllLearners(
	        String search,
	        Boolean emailVerified,
	        Status status,
	        int page,
	        int size) {

	    Pageable pageable = PageRequest.of(
	            page,
	            size,
	            Sort.by("createdAt").descending()
	    );

	    String searchValue = (search == null || search.isBlank()) ? "" : search;

	    // Handle optional filters
	    Boolean[] emailVerifiedFilter =
	            emailVerified == null ? new Boolean[]{true, false} : new Boolean[]{emailVerified};

	    Status[] statusFilter =
	            status == null ? Status.values() : new Status[]{status};

	    return learnerRepo.searchLearners(
	            searchValue,
	            emailVerifiedFilter,
	            statusFilter,
	            pageable
	    );
	}


}



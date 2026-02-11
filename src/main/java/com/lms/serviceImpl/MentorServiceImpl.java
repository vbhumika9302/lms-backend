package com.lms.serviceImpl;

import java.time.LocalDateTime;
//import java.util.List;

import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

//import com.ingage.lms_backend.model.Learner;
import com.lms.model.Mentor;
import com.lms.modelType.Role;
import com.lms.modelType.Status;
import com.lms.repository.MentorRepository;
import com.lms.requestDTO.CreateMentorRequestDTO;
import com.lms.requestDTO.UpdateMentorRequestDTO;
import com.lms.responseDTO.MentorResponseDTO;
import com.lms.service.MentorService;

@Service
public class MentorServiceImpl implements MentorService {

    private final MentorRepository mentorRepo;
    

    public MentorServiceImpl(MentorRepository mentorRepo) {
        this.mentorRepo = mentorRepo;
       
    }

    @Override
    public void createMentor(CreateMentorRequestDTO request) {

        if (mentorRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already registered");
        }

        Mentor mentor = new Mentor();
        mentor.setName(request.getName());
        mentor.setEmail(request.getEmail());
        mentor.setPassword(request.getPassword());
        mentor.setMobileNo(request.getMobileNo());
        mentor.setQualification(request.getQualification());
        mentor.setSkills(request.getSkills());
        mentor.setExperienceYears(request.getExperienceYears());
        mentor.setCurrentCompany(request.getCurrentCompany());
        mentor.setBio(request.getBio());

        mentor.setRole(Role.MENTOR);
        mentor.setEmailVerified(false);
        mentor.setApproved(false);
        mentor.setStatus(Status.ACTIVE);

        mentor.setCreatedAt(LocalDateTime.now());
        mentor.setUpdatedAt(LocalDateTime.now());

        mentorRepo.save(mentor);
    }

    @Override
    public void updateMentorById(String mentorId, UpdateMentorRequestDTO request) {

        Mentor mentor = mentorRepo.findById(mentorId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Mentor not found"));

        if (request.getName() != null) mentor.setName(request.getName());
        if (request.getMobileNo() != null) mentor.setMobileNo(request.getMobileNo());
        if (request.getQualification() != null) mentor.setQualification(request.getQualification());
        if (request.getSkills() != null) mentor.setSkills(request.getSkills());
        if (request.getExperienceYears() != null) mentor.setExperienceYears(request.getExperienceYears());
        if (request.getCurrentCompany() != null) mentor.setCurrentCompany(request.getCurrentCompany());
        if (request.getBio() != null) mentor.setBio(request.getBio());
        if (request.getApproved() != null) mentor.setApproved(request.getApproved());

        mentor.setUpdatedAt(LocalDateTime.now());

        mentorRepo.save(mentor);
    }

    @Override
    public MentorResponseDTO getMentorById(String mentorId) {

        Mentor mentor = mentorRepo.findById(mentorId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Mentor not found"));

        return mapToDTO(mentor);
    }

    @Override
    public void deleteMentorById(String mentorId) {

        Mentor mentor = mentorRepo.findById(mentorId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Mentor not found"));

        mentorRepo.delete(mentor);
    }


    @Override
	public Page<Mentor> getAllMentors(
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

	    return mentorRepo.searchMentors(
	            searchValue,
	            emailVerifiedFilter,
	            statusFilter,
	            pageable
	    );
    }

    // Helper method to map Mentor to DTO
    private MentorResponseDTO mapToDTO(Mentor mentor) {
        MentorResponseDTO dto = new MentorResponseDTO();
        dto.setId(mentor.getId());
        dto.setName(mentor.getName());
        dto.setEmail(mentor.getEmail());
        dto.setMobileNo(mentor.getMobileNo());
        dto.setRole(mentor.getRole());
        dto.setEmailVerified(mentor.isEmailVerified());
        dto.setApproved(mentor.getApproved());
        dto.setQualification(mentor.getQualification());
        dto.setSkills(mentor.getSkills());
        dto.setExperienceYears(mentor.getExperienceYears());
        dto.setCurrentCompany(mentor.getCurrentCompany());
        dto.setBio(mentor.getBio());
        dto.setCreatedAt(mentor.getCreatedAt());
        dto.setUpdatedAt(mentor.getUpdatedAt());
        return dto;
    }

	
}

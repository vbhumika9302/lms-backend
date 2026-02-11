package com.lms.service;

import org.springframework.data.domain.Page;


import com.lms.model.Mentor;
import com.lms.modelType.Status;
import com.lms.requestDTO.CreateMentorRequestDTO;
import com.lms.requestDTO.UpdateMentorRequestDTO;
import com.lms.responseDTO.MentorResponseDTO;

public interface MentorService {

    void createMentor(CreateMentorRequestDTO request);

    void updateMentorById(String mentorId, UpdateMentorRequestDTO request);

    MentorResponseDTO getMentorById(String mentorId);

    void deleteMentorById(String mentorId);

   

	Page<Mentor> getAllMentors(String search, Boolean emailVerified, Status statusEnum, int page, int size);

	
}

package com.lms.service;

import org.springframework.data.domain.Page;

import com.lms.model.Learner;
import com.lms.modelType.Status;
import com.lms.requestDTO.CreateLearnerRequestDTO;
import com.lms.requestDTO.UpdateLearnerRequestDTO;
import com.lms.responseDTO.LearnerResponseDTO;

public interface LearnerService {

    void createLearner(CreateLearnerRequestDTO request);

    void updateLearnerById(String learnerId, UpdateLearnerRequestDTO request);

    LearnerResponseDTO getLearnerById(String learnerId);

    void deleteLearnerById(String learnerId);

    Page<Learner> getAllLearners(
            String search,          // name OR email
            Boolean emailVerified,  // true / false / null
            Status status,          // ACTIVE / INACTIVE / SUSPENDED / null
            int page,
            int size
    );
}

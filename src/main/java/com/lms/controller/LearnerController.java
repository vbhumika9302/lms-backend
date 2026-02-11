package com.lms.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.lms.model.Learner;
import com.lms.modelType.Status;
import com.lms.requestDTO.CreateLearnerRequestDTO;
import com.lms.requestDTO.UpdateLearnerRequestDTO;
import com.lms.responseDTO.LearnerResponseDTO;
import com.lms.service.LearnerService;

@RestController
@RequestMapping("/learner/v1.0/")
public class LearnerController {

    private final LearnerService learnerService;

    public LearnerController(LearnerService learnerService) {
        this.learnerService = learnerService;
    }

    @PostMapping("/registerLearner")
    public ResponseEntity<String> registerLearner(
            @RequestBody CreateLearnerRequestDTO request) {

        learnerService.createLearner(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Learner registered successfully");
    }
    
    @PutMapping("/{learnerId}")
    public ResponseEntity<String> updateLearner(
            @PathVariable String learnerId,
            @RequestBody UpdateLearnerRequestDTO request) {

        learnerService.updateLearnerById(learnerId, request);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Learner updated successfully");
    }
    
    @GetMapping("/{learnerId}")
    public ResponseEntity<LearnerResponseDTO> getLearnerById(
            @PathVariable String learnerId) {

        return ResponseEntity.ok(
                learnerService.getLearnerById(learnerId)
        );
    }

    @DeleteMapping("/{learnerId}")
    public ResponseEntity<String> deleteLearnerById(
            @PathVariable String learnerId) {

        learnerService.deleteLearnerById(learnerId);

        return ResponseEntity.ok("Learner deleted successfully");
    }

    @GetMapping
    public ResponseEntity<Page<Learner>> getAllLearners(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Boolean emailVerified,
            @RequestParam(required = false) Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

//        Status statusEnum = null;
//        if (status != null) {
//            try {
//                statusEnum = Status.valueOf(status.toUpperCase());
//            } catch (IllegalArgumentException e) {
//                throw new ResponseStatusException(
//                        HttpStatus.BAD_REQUEST,
//                        "Invalid status value. Allowed: ACTIVE, INACTIVE, SUSPENDED"
//                );
//            }
//        }

        return ResponseEntity.ok(
                learnerService.getAllLearners(
                        search,
                        emailVerified,
                        status,
                        page,
                        size
                )
        );
    }


}

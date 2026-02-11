package com.lms.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.lms.model.Mentor;
import com.lms.requestDTO.CreateMentorRequestDTO;
import com.lms.requestDTO.UpdateMentorRequestDTO;
import com.lms.responseDTO.MentorResponseDTO;
import com.lms.service.MentorService;
import com.lms.modelType.Status;

import org.springframework.web.bind.annotation.RequestBody;


@RestController
	@RequestMapping("/mentor/v1.0/")
	public class MentorController {

	    private final MentorService mentorService;

	    public MentorController(MentorService mentorService) {
	        this.mentorService = mentorService;
	    }

	    @PostMapping("/registerMentor")
	    public ResponseEntity<String> registerMentor(
	            @RequestBody CreateMentorRequestDTO request) {

	        mentorService.createMentor(request);
	        return ResponseEntity
	                .status(HttpStatus.CREATED)
	                .body("Mentor registered successfully");
	    }

	    @PutMapping("/{mentorId}")
	    public ResponseEntity<String> updateMentor(
	            @PathVariable String mentorId,
	            @RequestBody UpdateMentorRequestDTO request) {

	        mentorService.updateMentorById(mentorId, request);
	        return ResponseEntity.ok("Mentor updated successfully");
	    }

	    @GetMapping("/{mentorId}")
	    public ResponseEntity<MentorResponseDTO> getMentorById(
	            @PathVariable String mentorId) {

	        return ResponseEntity.ok(
	                mentorService.getMentorById(mentorId));
	    }

	    @DeleteMapping("/{mentorId}")
	    public ResponseEntity<String> deleteMentor(
	            @PathVariable String mentorId) {

	        mentorService.deleteMentorById(mentorId);
	        return ResponseEntity.ok("Mentor deleted successfully");
	    }

	    @GetMapping
	    public ResponseEntity<Page<Mentor>> getAllMentors(
	            @RequestParam(required = false) String search,
	            @RequestParam(required = false) Boolean emailVerified,
	            @RequestParam(required = false) Status status,
	            @RequestParam(defaultValue = "0") int page,
	            @RequestParam(defaultValue = "10") int size) {

//	        Status statusEnum = null;
//	        if (status != null) {
//	            try {
//	                statusEnum = Status.valueOf(status.toUpperCase());
//	            } catch (IllegalArgumentException e) {
//	                throw new ResponseStatusException(
//	                        HttpStatus.BAD_REQUEST,
//	                        "Invalid status value. Allowed: ACTIVE, INACTIVE, SUSPENDED"
//	                );
//	            }
//	        }

	        return ResponseEntity.ok(
	                mentorService.getAllMentors(
	                        search,
	                        emailVerified,
	                        status,
	                        page,
	                        size
	                )
	        );
	    }
	}



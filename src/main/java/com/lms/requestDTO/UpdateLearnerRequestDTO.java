package com.lms.requestDTO;

import com.lms.modelType.Status;

import lombok.Data;

@Data
public class UpdateLearnerRequestDTO {

	private String name;
    private String mobileNo;
    private String collegeName;
    private String educationQualification;
    private Status status;
}

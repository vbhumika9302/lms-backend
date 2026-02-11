package com.lms.requestDTO;

import java.util.List;

import lombok.Data;

@Data
public class UpdateMentorRequestDTO {

    private String name;
    private String mobileNo;
    private String qualification;
    private List<String> skills;
    private Integer experienceYears;
    private String currentCompany;
    private String bio;
    private Boolean approved;
}

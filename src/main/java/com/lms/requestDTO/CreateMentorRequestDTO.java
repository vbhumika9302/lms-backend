package com.lms.requestDTO;

import java.util.List;

import lombok.Data;

@Data
public class CreateMentorRequestDTO {

    private String name;
    private String email;
    private String password;
    private String mobileNo;

    private String qualification;
    private List<String> skills;
    private int experienceYears;
    private String currentCompany;
    private String bio;
}

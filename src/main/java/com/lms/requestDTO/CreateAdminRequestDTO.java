package com.lms.requestDTO;

import lombok.Data;

@Data
public class CreateAdminRequestDTO {

    private String name;

    private String email;

    private String password;

    private String mobileNo;
}

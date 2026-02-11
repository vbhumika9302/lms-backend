package com.lms.requestDTO;

import lombok.Data;

@Data
public class UpdateAdminRequestDTO {

    private String name;

    private String mobileNo;

    private String password;   // optional (only if admin wants to change)
}

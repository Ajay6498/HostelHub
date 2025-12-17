package com.java.hm.requestdto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ProfileUpdateDto {

    private String current_address;
    private String permenent_address;
    private LocalDate dob;
    private long aadharNo;
    private String education;
    private String parents_name;
    private long parents_mobNo;
    private String maritial_status;
    private String profession;

}

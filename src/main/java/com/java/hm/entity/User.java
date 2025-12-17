package com.java.hm.entity;

import java.time.LocalDate;

 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "hostel_users")
public class User {
    
    
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer userId;
    private String firstName;
    private String lastName;
    private String current_address;
    private String permenent_address;
    private LocalDate dob;
    private String email;
    private Long mobNo;
    private Long aadharNo;
    private String education;
    private String parents_name;
    private Long parents_mobNo;
    private String gender;
    private String marritial_status;
    private String profession;
    private String userName;
    private String password;
}

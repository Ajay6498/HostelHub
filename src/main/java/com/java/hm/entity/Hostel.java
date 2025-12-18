package com.java.hm.entity;

 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Hostel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer hostelId;
    private String name;
    private String email;
    private String address;
    private Long contactNo;
    private String type;
    private String website;
    private String image;

      

    @ManyToOne
    @JoinColumn(name = "org_id")
    public Organization organization;


}

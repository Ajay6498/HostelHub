package com.java.hm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.java.hm.entity.Organization;
import com.java.hm.service.OrganizationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class OrganizationController {


    @Autowired
    private OrganizationService organizationService;

    @PostMapping("/add")
    public ResponseEntity<String> addOrganization(@RequestBody Organization organization) {
        
        String msg = organizationService.addOrganizatin(organization);

        return new ResponseEntity<>(msg, HttpStatus.CREATED);
        
    }


    @GetMapping("/get/{name}")
    public ResponseEntity<Organization> getOrganizationByName(@RequestParam String name) {
        Organization organization = organizationService.getOrganization(name);

        return new ResponseEntity<>(organization,HttpStatus.OK);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Organization>> getAllOrganization() {
        
        List<Organization> organizations = organizationService.getAllOrganizations();

        return new ResponseEntity<>(organizations,HttpStatus.OK);

    }

    @DeleteMapping("/delete/{name}")
    public ResponseEntity<String> deleteOganizationByName(@RequestParam String name){

        String msg = organizationService.deleteOrganization(name);

        return new ResponseEntity<>(msg,HttpStatus.OK);
        
    }
    
    
    


    
}

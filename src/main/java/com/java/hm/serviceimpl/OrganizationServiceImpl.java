package com.java.hm.serviceimpl;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.java.hm.entity.Organization;
import com.java.hm.exception.OrganizationException;
import com.java.hm.repo.OrganizationRepo;
import com.java.hm.service.OrganizationService;

@Service
public class OrganizationServiceImpl implements OrganizationService {

    @Autowired
    private OrganizationRepo organizationRepo;

    @Override
    public String addOrganizatin(Organization organization) {
        organizationRepo.save(organization);
        return "Organization Added Successfully  : " + organization.getName();
    }

    @Override
    public Organization getOrganization(String name) {

        Organization organization = organizationRepo.findByName(name);
        if (organization == null) {
            throw new OrganizationException("Organization Not found", HttpStatus.NOT_FOUND);
        }
        return organization;

    }

    @Override
    public List<Organization> getAllOrganizations() {

        List<Organization> organizations = organizationRepo.findAll();
        if (organizations == null) {
            throw new OrganizationException("Organization Not found", HttpStatus.NOT_FOUND);
        }

        return organizations;
    }

    @Override
    public String deleteOrganization(String name) {
        organizationRepo.deleteOrganizatinByName(name);
        return "Organization Deleted Successfully : " + name;
    }

}

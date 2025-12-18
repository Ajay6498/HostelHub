package com.java.hm.service;

import java.util.List;

import com.java.hm.entity.Organization;

public interface OrganizationService {

    public String addOrganizatin(Organization organization);

    public Organization getOrganization(String name);

    public List<Organization> getAllOrganizations();

    public String deleteOrganization(String name);

}

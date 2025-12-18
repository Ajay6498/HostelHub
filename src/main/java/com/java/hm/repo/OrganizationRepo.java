package com.java.hm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java.hm.entity.Organization;

public interface OrganizationRepo extends JpaRepository<Organization, Integer> {

    Organization findByName(String name);

    void deleteOrganizatinByName(String Name);

}

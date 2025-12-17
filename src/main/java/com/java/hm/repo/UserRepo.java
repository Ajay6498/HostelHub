package com.java.hm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.java.hm.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {
    boolean existsByUserName(String userName);
    boolean existsByEmail(String email);
    User findByUserName(String userName);
    void deleteByUserName(String userName); 


    

}

 
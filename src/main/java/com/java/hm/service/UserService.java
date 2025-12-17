package com.java.hm.service;

import java.util.List;

import com.java.hm.entity.User;
import com.java.hm.requestdto.ProfileUpdateDto;
import com.java.hm.requestdto.SignUpDto;

public interface UserService {
     
   public String signupUser(SignUpDto signupDto);
   public String updateUser(String userName, ProfileUpdateDto dto);
   public User getUserByUsername(String userName);
   public List<User> getUsers();
   public void deleteUserByUsername(String userName);
    
}

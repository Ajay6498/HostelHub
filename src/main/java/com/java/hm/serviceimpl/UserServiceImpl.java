package com.java.hm.serviceimpl;

 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.java.hm.entity.User;
import com.java.hm.exception.UserException;
import com.java.hm.repo.UserRepo;
import com.java.hm.requestdto.ProfileUpdateDto;
import com.java.hm.requestdto.SignUpDto;
import com.java.hm.service.UserService;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService {

@Autowired
private UserRepo userRepo;

     
    @Override
    public String signupUser(SignUpDto signupDto) {
        User user = new User();
        user.setFirstName(signupDto.getFirstName());
        user.setLastName(signupDto.getLastName());
        user.setUserName(signupDto.getUserName());
        user.setPassword(signupDto.getPassword());
        user.setEmail(signupDto.getEmail());
        user.setMobNo(signupDto.getMobNo());
        user.setGender(signupDto.getGender());
        boolean userExist = userRepo.existsByUserName(signupDto.getUserName());
        boolean emailExist = userRepo.existsByEmail(signupDto.getEmail());
        if(userExist){
            throw new UserException("UserName Already Exist", HttpStatus.CREATED);
        }
        if(emailExist){
            throw new UserException("Email Already Exist", HttpStatus.CREATED);
        }
        userRepo.save(user);
        return "Signup Successful";
    
    }

    @Override
    public String updateUser(String userName, ProfileUpdateDto dto) {
       User user = userRepo.findByUserName(userName);
        if(user == null){
            throw new UserException("Username Not Found", HttpStatus.NOT_FOUND);
        }
        user.setCurrent_address(dto.getCurrent_address());
        user.setPermenent_address(dto.getPermenent_address());
        user.setDob(dto.getDob());
        user.setAadharNo(dto.getAadharNo());
        user.setEducation(dto.getEducation());
        user.setParents_name(dto.getParents_name());
        user.setParents_mobNo(dto.getParents_mobNo());
        user.setProfession(dto.getProfession());
        user.setMarritial_status(dto.getMaritial_status());
        userRepo.save(user);
        return "User Updated Successfully";
    }

    @Override
    public User getUserByUsername(String userName) {
        User user = userRepo.findByUserName(userName);
        if(user == null){
            throw new UserException("Username Not Found", HttpStatus.NOT_FOUND);
        }
        return user;
    
    }

    @Override
    public List<User> getUsers() {
       List<User> users = userRepo.findAll();
        return users;
    }

    @Override
    @Transactional
    // Why Transactional use here?  
    // SELECT → does NOT require a transaction  and INSERT / UPDATE / DELETE → REQUIRES a transaction
    public void deleteUserByUsername(String userName) {
      userRepo.deleteByUserName(userName);
    }
    
}

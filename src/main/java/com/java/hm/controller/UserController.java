package com.java.hm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.java.hm.constant.ConstantMessages;
import com.java.hm.requestdto.ProfileUpdateDto;
import com.java.hm.requestdto.SignUpDto;
import com.java.hm.service.UserService;

@RestController
public class UserController {
 @Autowired
    UserService userService;

    @PostMapping("signup")
    public ResponseEntity<?> singupUser(@RequestBody SignUpDto dto){
        userService.signupUser(dto);
        return new ResponseEntity<>(ConstantMessages.USER_CREATED, HttpStatus.CREATED);
    }

    @PostMapping("profile/{userName}")
    public ResponseEntity<?> updateUser(@PathVariable String userName, @RequestBody ProfileUpdateDto dto){
        userService.updateUser(userName,dto);
        return new ResponseEntity<>(ConstantMessages.USER_UPDATED, HttpStatus.CREATED);
    }

    @GetMapping("user/{userName}")
    public ResponseEntity<?> getUserByUsername(@RequestParam String userName){
        return new ResponseEntity<>(userService.getUserByUsername(userName), HttpStatus.OK);
    }

    @GetMapping("users")
    public ResponseEntity<?> getUsers(){
        return new ResponseEntity<>(userService.getUsers(),HttpStatus.OK);
    }

    @DeleteMapping("delete/{userName}")
    public ResponseEntity<?> deleteUserByUsername(@RequestParam String userName){
        userService.deleteUserByUsername(userName);
        return new ResponseEntity<>(ConstantMessages.USER_DELETED, HttpStatus.OK);
    }


}

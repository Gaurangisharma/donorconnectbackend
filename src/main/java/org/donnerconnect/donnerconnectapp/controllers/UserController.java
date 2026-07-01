package org.donnerconnect.donnerconnectapp.controllers;

import org.donnerconnect.donnerconnectapp.dto.UserDTO;
import org.donnerconnect.donnerconnectapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("donnerconnect/User")
public class UserController {

    @Autowired
    UserService service;

    @PostMapping("/register")
    public ResponseEntity<UserDTO> getUserRegistered(@RequestBody UserDTO dto){
        UserDTO userObj=service.registerUser( dto);
        return new ResponseEntity<>(userObj, HttpStatus.CREATED);

    }
    @GetMapping("/greet")
    public String greeting(){
        return "welcome!!";
    }




}
